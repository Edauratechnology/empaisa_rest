package com.flexipaisa.security.contoller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.util.Pair;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.flexipaisa.security.dto.BankAccountDto;
import com.flexipaisa.security.dto.BeneficiaryDto;
import com.flexipaisa.security.dto.BusinessActivityDto;
import com.flexipaisa.security.dto.ESignUpload;
import com.flexipaisa.security.dto.LLPDto;
import com.flexipaisa.security.dto.OrderDto;
import com.flexipaisa.security.dto.OrganizationDetailDto;
import com.flexipaisa.security.dto.PaidEmiDto;
import com.flexipaisa.security.dto.PartnershipFirmDto;
import com.flexipaisa.security.dto.PvtPublicLtdDto;
import com.flexipaisa.security.dto.SendOtp;
import com.flexipaisa.security.dto.SoleProprietorDto;
import com.flexipaisa.security.dto.SuccessResponse;
import com.flexipaisa.security.dto.UserActivate;
import com.flexipaisa.security.dto.UserInfoDto;
import com.flexipaisa.security.dto.UserKycRequest;
import com.flexipaisa.security.dto.UserProfileRequest;
import com.flexipaisa.security.exception.BadRequestException;
import com.flexipaisa.security.exception.ConflictException;
import com.flexipaisa.security.exception.InternalServerError;
import com.flexipaisa.security.exception.ResourceNotFoundException;
import com.flexipaisa.security.model.Order;
import com.flexipaisa.security.model.OrderStatus;
import com.flexipaisa.security.model.OrganizationDetails;
import com.flexipaisa.security.model.UserInfo;
import com.flexipaisa.security.service.UserInfoService;

@RestController
@RequestMapping("/api/v1/user")
@CrossOrigin(origins = "*")
public class UserController {
	@Autowired
	private UserInfoService userService;

	@Value("${file.upload.folder}")
	String folderPath;

	@Value("${file.cdn.url}")
	String cdnURL;

	@GetMapping
	public ResponseEntity<UserInfoDto> getUserById(@RequestParam(name = "username") String username) {
		UserInfoDto userInfo = userService.findCompleteUserDataByMobileNumber(username);
		if (userInfo == null)
			throw new ResourceNotFoundException("Please enter a valid mobile number.");

		return new ResponseEntity<>(userInfo, HttpStatus.OK);
	}

	@GetMapping("/list")
	public ResponseEntity<List<UserInfoDto>> getUserList() {
		List<UserInfoDto> userInfo = userService.getUserList();
		return new ResponseEntity<>(userInfo, HttpStatus.OK);
	}

	@PostMapping("/signup")
	public ResponseEntity<SuccessResponse> createUser(@RequestBody UserInfoDto userInfo) {
		Long insertedId = 0L;
		if (null == userInfo.getMobileNumber() && null != userInfo.getEmail() && null != userInfo.getPassword()) {
			insertedId = userService.insertUser(userInfo, false);
		} else if (null != userInfo.getMobileNumber()) {
			insertedId = userService.insertUser(userInfo, true);
		} else {
			throw new BadRequestException("Please provide email or mobile number");
		}

		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(insertedId);
		if (null != userInfo.getMobileNumber())
			successResponse.setMessage("Otp send on your mobile number");
		else
			successResponse.setMessage("Otp send on your email");
		successResponse.setSuccess(true);
		return new ResponseEntity<SuccessResponse>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/send_otp")
	public ResponseEntity<SuccessResponse> sendOTP(@RequestBody SendOtp sendOtp) {
		UserInfo userInfo;
		if (sendOtp.getEmail() != null && sendOtp.getMobileNumber() == null) {
			userInfo = userService.getUserInfoByUserName(String.valueOf(sendOtp.getEmail()));
		} else if (sendOtp.getEmail() == null && sendOtp.getMobileNumber() != null) {
			userInfo = userService.getUserInfoByUserName(String.valueOf(sendOtp.getMobileNumber()));
		} else {
			throw new BadRequestException("Please provide email or mobile number / one of them");
		}

		if (userInfo == null)
			throw new ResourceNotFoundException("Please enter a valid email or mobile number.");

		if (sendOtp.getEmail() != null) {
			userService.sendOTP(sendOtp.getEmail(), false, userInfo);
		} else {
			userService.sendOTP(sendOtp.getMobileNumber(), true, userInfo);
		}

		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setMessage("Otp send");
		successResponse.setSuccess(true);
		return new ResponseEntity<SuccessResponse>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/kyc")
	public ResponseEntity<SuccessResponse> userKyc(@RequestBody UserKycRequest userKyc) {
		UserInfo info = userService.findUserById(userKyc.getUserId());

		if (info == null)
			throw new ResourceNotFoundException("Pls provide a valid user id");

		if (info.getUserKyc() != null)
			throw new ConflictException("Kyc is already done.");

		Long insertedId = userService.userKyc(userKyc, info);
		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(insertedId);
		successResponse.setMessage("Kyc successfully");
		successResponse.setSuccess(true);
		return new ResponseEntity<SuccessResponse>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/org_detail")
	public ResponseEntity<SuccessResponse> organizationDetails(@RequestBody OrganizationDetailDto organizationDetails) {
		UserInfo info = userService.findUserById(organizationDetails.getUserId());
		if (info == null)
			throw new ResourceNotFoundException("Pls provide a valid user id");
		Set<OrganizationDetails> set = info.getOrganizationDetails();
		if(set !=null) {
			set = set.stream()
					.filter(data -> data.getOrder()!=null &&  Arrays
							.asList(OrderStatus.DRAFT, OrderStatus.INPROGRESS, OrderStatus.OPEN, OrderStatus.CREDIT)
							.contains(data.getOrder().getOrderStatus())).collect(Collectors.toSet());
			if(!set.isEmpty())
				throw new InternalServerError("You already have record in open state.");
		}
			
		Long insertedId = userService.insertOrganizationDetails(organizationDetails, info);
		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(insertedId);
		successResponse.setMessage("Record inserted");
		successResponse.setSuccess(true);
		return new ResponseEntity<SuccessResponse>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/firm/{type}/{userId}/{orgId}")
	public ResponseEntity<SuccessResponse> firmType(@PathVariable(name = "type") String type,
			@PathVariable(name = "userId") Long userId, @PathVariable(name = "orgId") Long orgId,
			@RequestBody String body) throws JsonParseException, JsonMappingException, IOException {
		UserInfo info = userService.findUserById(userId);
		if (info == null)
			throw new ResourceNotFoundException("Pls provide a valid user id");

		OrganizationDetails organizationDetails = userService.findOrgnizationDetailsByUserId(orgId);
		if (organizationDetails == null)
			throw new ResourceNotFoundException("Pls provide organization details first.");
		ObjectMapper mapper = new ObjectMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		Long id;
		switch (type) {
		case "sole":
			if (organizationDetails.getSoleProprietor() != null)
				throw new ConflictException("Sole is already for this organization.");
			SoleProprietorDto soleProprietor = mapper.readValue(body, SoleProprietorDto.class);

			id = userService.insertSolePropretor(soleProprietor, organizationDetails);
			// userService.updateSoleProprietorId(userId, id);
			break;
		case "partner":
			if (organizationDetails.getPartnershipFirm() != null)
				throw new ConflictException("Partnership is already for this organization.");
			PartnershipFirmDto partnershipFirmDto = mapper.readValue(body, PartnershipFirmDto.class);
			id = userService.insertPartnershipFirm(partnershipFirmDto, organizationDetails);
			// userService.updatePartnershipFirmId(userId, id);
			break;
		case "llp":
			if (organizationDetails.getLlp() != null)
				throw new ConflictException("LLP is already for this organization.");
			LLPDto llp = mapper.readValue(body, LLPDto.class);
			id = userService.insertLLP(llp, organizationDetails);
			// userService.updateLLPId(userId, id);
			break;
		case "pvt":
			if (organizationDetails.getPvtPublicLtd() != null)
				throw new ConflictException("PvtPublic is already for this organization.");
			PvtPublicLtdDto pvtPublicLtd = mapper.readValue(body, PvtPublicLtdDto.class);
			id = userService.insertPvtPublicLtd(pvtPublicLtd, organizationDetails);
			// userService.updatePvtPublicId(userId, id);
			break;
		default:
			throw new BadRequestException("Please pass a valid firm type");
		}

		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(id);
		successResponse.setMessage("Record inserted");
		successResponse.setSuccess(true);
		return new ResponseEntity<SuccessResponse>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/business_activity")
	public ResponseEntity<SuccessResponse> businessActivity(@RequestBody BusinessActivityDto businessActivity) {
		UserInfo userInfo = userService.findUserById(businessActivity.getUserId());
		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid user id.");
		}
		Long id = userService.insertBusinessActivity(businessActivity, userInfo);

		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(id);
		successResponse.setMessage("Record Inserted");
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/user_profile")
	public ResponseEntity<SuccessResponse> updateUserProfile(@RequestBody UserProfileRequest userProfileRequest) {
		UserInfo userInfo = userService.findUserById(userProfileRequest.getUserId());
		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid user id.");
		}
		userService.updateUserProfile(userProfileRequest, userInfo);

		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setMessage("Profile Update");
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/bank_account")
	public ResponseEntity<SuccessResponse> bankAccount(@RequestBody BankAccountDto bankAccount) {
		UserInfo userInfo = userService.findUserById(bankAccount.getUserId());

		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid user id.");
		}
		Long id = userService.insertBankAccount(bankAccount, userInfo);

		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(id);
		successResponse.setMessage("Record Inserted");
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/validate_otp")
	public ResponseEntity<SuccessResponse> activateUser(@RequestBody UserActivate userActivate) {
		UserInfo userInfo;
		if (userActivate.getEmail() != null && userActivate.getMobileNumber() == null) {
			userInfo = userService.getUserInfoByUserName(String.valueOf(userActivate.getEmail()));
		} else if (userActivate.getEmail() == null && userActivate.getMobileNumber() != null) {
			userInfo = userService.getUserInfoByUserName(String.valueOf(userActivate.getMobileNumber()));
		} else {
			throw new BadRequestException("Please provide email or mobile number / one of them");
		}

		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid mobile number.");
		}

		userService.validateOTP(userActivate, userInfo);

		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setMessage("Valid OTP.");
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/upload")
	public ResponseEntity<SuccessResponse> singleFileUpload(@RequestParam("file") MultipartFile file)
			throws IOException {
		byte[] byte1 = file.getBytes();
		Path path = Paths
				.get(folderPath + String.valueOf(System.currentTimeMillis()) + "_" + file.getOriginalFilename());
		Files.write(path, byte1);
		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setMessage(cdnURL.concat(path.getFileName().toString()));
		successResponse.setSuccess(true);
		return new ResponseEntity<SuccessResponse>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/e_sign")
	public ResponseEntity<SuccessResponse> updateESignDocument(@RequestBody ESignUpload eSignUpload) {
		UserInfo userInfo = userService.findUserById(eSignUpload.getUserId());
		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid user id.");
		}
		OrganizationDetails organizationDetails = userService.findOrgDetailById(eSignUpload.getOrgId());
		if (organizationDetails == null)
			throw new ResourceNotFoundException("Please enter a valid organization id.");
		userService.updateESignDocument(eSignUpload, userInfo,organizationDetails);
		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setMessage("Record update successfully");
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}

	@PostMapping("/create_order")
	public ResponseEntity<SuccessResponse> createOrder(@RequestBody OrderDto orderDto) {
		UserInfo userInfo = userService.findUserById(orderDto.getUserId());
		OrganizationDetails organizationDetails = userService.findOrgDetailById(orderDto.getOrgId());
		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid user id.");
		}
		if (organizationDetails == null)
			throw new ResourceNotFoundException("Please enter a valid organization id.");
		
		if(userInfo.getId() != organizationDetails.getUserInfo().getId())
			throw new ResourceNotFoundException("User id is not mapped with organization id.");
		
		if(organizationDetails.getOrder() == null)
			throw new ResourceNotFoundException("Order is not created yet. Pls try again.");
		
		Pair<String, Long> pair = userService.updateOrder(orderDto,organizationDetails);
		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(pair.getSecond());
		successResponse.setMessage(pair.getFirst());
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}
	
	@PostMapping("/status")
	public ResponseEntity<SuccessResponse> statusChanged(@RequestBody OrderDto orderDto) {
		UserInfo userInfo = userService.findUserById(orderDto.getUserId());
		OrganizationDetails organizationDetails = userService.findOrgDetailById(orderDto.getOrgId());
		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid user id.");
		}
		if (organizationDetails == null)
			throw new ResourceNotFoundException("Please enter a valid organization id.");
		
		if(userInfo.getId() != organizationDetails.getUserInfo().getId())
			throw new ResourceNotFoundException("User id is not mapped with organization id.");
		
		if(organizationDetails.getOrder() == null)
			throw new ResourceNotFoundException("Order is not created yet. Pls try again.");
		
		Long id = userService.updateOrderStatus(orderDto,organizationDetails);
		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(id);
		successResponse.setMessage("record updated");
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}
	
	@PostMapping("/update_interest")
	public ResponseEntity<SuccessResponse> updateInterest(@RequestBody OrderDto orderDto) {
		UserInfo userInfo = userService.findUserById(orderDto.getUserId());
		OrganizationDetails organizationDetails = userService.findOrgDetailById(orderDto.getOrgId());
		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid user id.");
		}
		if (organizationDetails == null)
			throw new ResourceNotFoundException("Please enter a valid organization id.");
		
		if(userInfo.getId() != organizationDetails.getUserInfo().getId())
			throw new ResourceNotFoundException("User id is not mapped with organization id.");
		
		if(organizationDetails.getOrder() == null)
			throw new ResourceNotFoundException("Order is not created yet. Pls try again.");
		
		Long id = userService.updateInterest(orderDto,organizationDetails);
		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(id);
		successResponse.setMessage("record updated");
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}
	
	@PostMapping("/emi")
	public ResponseEntity<SuccessResponse> paidEmi(@RequestBody PaidEmiDto paidEmiDto) {
		UserInfo userInfo = userService.findUserById(paidEmiDto.getUserId());
		Order order = userService.findOrderByOrderId(paidEmiDto.getOrderId());
		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid user id.");
		}
		if (order == null)
			throw new ResourceNotFoundException("Please enter a valid order id.");
		
		if(userInfo.getId() != order.getUserInfo().getId())
			throw new ResourceNotFoundException("User id is not mapped with order id.");
		
		Long id = userService.savePaidEmiData(paidEmiDto,order);
		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(id);
		successResponse.setMessage("record updated");
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}
	
	@PostMapping("/add_beneficiary")
	public ResponseEntity<SuccessResponse> addBeneficiary(@RequestBody BeneficiaryDto beneficiaryDto) {
		UserInfo userInfo = userService.findUserById(beneficiaryDto.getUserId());
		Order order = userService.findOrderByOrderId(beneficiaryDto.getOrderId());
		if (userInfo == null) {
			throw new ResourceNotFoundException("Please enter a valid user id.");
		}
		if (order == null)
			throw new ResourceNotFoundException("Please enter a valid order id.");
		
		if(userInfo.getId() != order.getUserInfo().getId())
			throw new ResourceNotFoundException("User id is not mapped with order id.");
		
		if(order.getBeneficiary()!=null) {
			throw new InternalServerError("Beneficiary already add for this loan request.");
			
		}
		
		Long id = userService.addBeneficiary(beneficiaryDto,order);
		SuccessResponse successResponse = new SuccessResponse();
		successResponse.setId(id);
		successResponse.setMessage("record updated");
		successResponse.setSuccess(true);
		return new ResponseEntity<>(successResponse, HttpStatus.OK);
	}
}
