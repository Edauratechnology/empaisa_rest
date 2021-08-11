package com.flexipaisa.security.service;

import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.util.Pair;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.flexipaisa.security.dto.BankAccountDto;
import com.flexipaisa.security.dto.BeneficiaryDto;
import com.flexipaisa.security.dto.BusinessActivityDto;
import com.flexipaisa.security.dto.ESignUpload;
import com.flexipaisa.security.dto.InterestCalculatorDto;
import com.flexipaisa.security.dto.LLPDto;
import com.flexipaisa.security.dto.OrderDto;
import com.flexipaisa.security.dto.OrderDtoResponse;
import com.flexipaisa.security.dto.OrganizationDetailDto;
import com.flexipaisa.security.dto.PaidEmiDto;
import com.flexipaisa.security.dto.PartnershipFirmDto;
import com.flexipaisa.security.dto.PvtPublicLtdDto;
import com.flexipaisa.security.dto.SoleProprietorDto;
import com.flexipaisa.security.dto.UserActivate;
import com.flexipaisa.security.dto.UserInfoDto;
import com.flexipaisa.security.dto.UserKycDto;
import com.flexipaisa.security.dto.UserKycRequest;
import com.flexipaisa.security.dto.UserProfileRequest;
import com.flexipaisa.security.exception.BadRequestException;
import com.flexipaisa.security.exception.ConflictException;
import com.flexipaisa.security.exception.InternalServerError;
import com.flexipaisa.security.exception.ResourceNotFoundException;
import com.flexipaisa.security.model.BankAccount;
import com.flexipaisa.security.model.Beneficiary;
import com.flexipaisa.security.model.BusinessActivity;
import com.flexipaisa.security.model.InterestCalculator;
import com.flexipaisa.security.model.LLP;
import com.flexipaisa.security.model.Order;
import com.flexipaisa.security.model.OrderStatus;
import com.flexipaisa.security.model.OrganizationDetails;
import com.flexipaisa.security.model.PaidEmi;
import com.flexipaisa.security.model.PartnershipFirm;
import com.flexipaisa.security.model.PvtPublicLtd;
import com.flexipaisa.security.model.SoleProprietor;
import com.flexipaisa.security.model.UserInfo;
import com.flexipaisa.security.model.UserKyc;
import com.flexipaisa.security.model.UserOtp;
import com.flexipaisa.security.repository.BankAccountJpaRepository;
import com.flexipaisa.security.repository.BeneficiaryJpaRepository;
import com.flexipaisa.security.repository.BusinessActivityJpaRepository;
import com.flexipaisa.security.repository.LLPJpaRepository;
import com.flexipaisa.security.repository.OrderJpaRepository;
import com.flexipaisa.security.repository.OrganizationDetailsJpaRepository;
import com.flexipaisa.security.repository.PaidEmiJpaRepository;
import com.flexipaisa.security.repository.PartnershipFirmJpaRepository;
import com.flexipaisa.security.repository.PvtPublicLtdJpaRepository;
import com.flexipaisa.security.repository.SoleProprietorJpaRepository;
import com.flexipaisa.security.repository.UserInfoJpaRepository;
import com.flexipaisa.security.repository.UserKycJpaRepository;
import com.flexipaisa.security.repository.UserOtpJpaRepository;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

@Repository
@Transactional
public class UserInfoService {

	private static final String SOMETHING_WENT_WRONG = "Something went wrong";

	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	RestTemplate restTemplate;

	@Value("${smshubgateway.apiKey}")
	String apiKey;

	@Value("${smshubgateway.senderId}")
	String senderId;

	@Value("${message.body}")
	String message;

	@Autowired
	UserInfoJpaRepository userInfoJpaRepository;

	@Autowired
	UserOtpJpaRepository userOtpJpaRepository;

	@Autowired
	UserKycJpaRepository userKycJpaRepository;

	@Autowired
	OrganizationDetailsJpaRepository organizationDetailsJpaRepository;

	@Autowired
	SoleProprietorJpaRepository soleProprietorJpaRepository;

	@Autowired
	PartnershipFirmJpaRepository partnershipFirmJpaRepository;

	@Autowired
	PvtPublicLtdJpaRepository pvtPublicLtdJpaRepository;

	@Autowired
	LLPJpaRepository llpJpaRepository;

	@Autowired
	BusinessActivityJpaRepository businessActivityJpaRepository;

	@Autowired
	BankAccountJpaRepository bankAccountJpaRepository;

	@Autowired
	OrderJpaRepository orderJpaRepository;

	@Autowired
	PaidEmiJpaRepository paidEmiJpaRepository;

	@Autowired
	private JavaMailSender javaMailSender;

	@Autowired
	BeneficiaryJpaRepository beneficiaryJpaRepository;

	private String getOTP(int count) {
		String SALTCHARS = "abcdefghijklmnopqrstuvwxyz1234567890";
		StringBuilder salt = new StringBuilder();
		Random rnd = new Random();
		while (salt.length() < count) { // length of the random string.
			int index = (int) (rnd.nextFloat() * SALTCHARS.length());
			salt.append(SALTCHARS.charAt(index));
		}
		String saltStr = salt.toString();
		return saltStr;
	}

	public boolean validateOTP(UserActivate userActivate, UserInfo userInfo) {
		List<UserOtp> userOtp = userOtpJpaRepository.findByOtpAndUserByOrderByValidFrom(userActivate.getOtp(),
				userInfo);

		if (userOtp == null || userOtp.size() < 1)
			throw new ResourceNotFoundException("Please enter a valid otp.");

		userInfo.setIsActive(true);
		userInfoJpaRepository.save(userInfo);
		return userOtp == null;
	}

	public UserInfo getUserInfoByUserName(String mobileNumber) {
		UserInfo userInfo = userInfoJpaRepository.findByMobileNumberOrEmail(mobileNumber);
		if (userInfo == null)
			throw new ResourceNotFoundException("Username not found.");
		return userInfo;
	}

	public Long insertUser(UserInfoDto userInfo, boolean isMobile) {
		String otp = getOTP(6);
		UserInfo info;
		if (userInfo.getMobileNumber() != null)
			info = userInfoJpaRepository.findByMobileNumber(userInfo.getMobileNumber());
		else
			info = userInfoJpaRepository.findByEmail(userInfo.getEmail());
		if (info != null && info.getIsActive() != null) {
			if (!info.getIsActive())
				userInfoJpaRepository.delete(info);
			else
				throw new ConflictException("Username is already exist.");
		}

		info = new UserInfo();
		info.setEmail(userInfo.getEmail());
		info.setIsActive(false);
		info.setMobileNumber(userInfo.getMobileNumber());
		info.setName(userInfo.getName());
		info.setPassword(userInfo.getPassword());
		info.setProfileURL(userInfo.getProfileURL());

		if (isMobile) {
			return insertUserDataForMobile(info, otp);
		} else {
			return insertUserDataForEmail(info, otp);
		}

	}

	private Long insertUserDataForEmail(UserInfo userInfo, String otp) {
		userInfo.setPassword(bCryptPasswordEncoder.encode(userInfo.getPassword()));
		UserInfo insertedUser = userInfoJpaRepository.save(userInfo);

		if (insertedUser != null && insertedUser.getId() > 0) {
			String isSend = null;
			isSend = sendEmail("Activate account", userInfo.getEmail(), otp);
			if (null == isSend) {
				UserOtp userOtp = new UserOtp();
				userOtp.setOtp(otp);
				userOtp.setUserInfo(insertedUser);
				userOtp.setValidFrom(new Timestamp(new Date().getTime()));
				userOtp.setValidTo(new Timestamp(new Date().getTime() + TimeUnit.MINUTES.toMillis(15)));
				userOtpJpaRepository.save(userOtp);
			} else
				throw new InternalServerError(SOMETHING_WENT_WRONG);
			return insertedUser.getId();
		} else {
			throw new InternalServerError(SOMETHING_WENT_WRONG);
		}
	}

	private Long insertUserDataForMobile(UserInfo userInfo, String otp) {
		UserInfo insertedUser = userInfoJpaRepository.save(userInfo);

		if (insertedUser != null && insertedUser.getId() > 0) {
			String isSend = null;
			try {
				isSend = sendOtp(String.valueOf(userInfo.getMobileNumber()), otp);
			} catch (UnsupportedEncodingException e) {
				e.printStackTrace();
			}
			if (null == isSend) {
				UserOtp userOtp = new UserOtp();
				userOtp.setOtp(otp);
				userOtp.setUserInfo(insertedUser);
				userOtp.setValidFrom(new Timestamp(new Date().getTime()));
				userOtp.setValidTo(new Timestamp(new Date().getTime() + TimeUnit.MINUTES.toMillis(15)));
				userOtpJpaRepository.save(userOtp);
			} else
				throw new InternalServerError(isSend);
			return insertedUser.getId();
		} else {
			throw new InternalServerError(SOMETHING_WENT_WRONG);
		}
	}

	private String sendOtp(String mobileNumber, String otp) throws UnsupportedEncodingException {
		try {
			String channel = "2";
			String DCS = "0";
			String flashsms = "0";
			String mobile = "91" + mobileNumber;
			String msg = String.format(message, otp);
			String route = "31";

			String requestUrl = "https://www.smsgatewayhub.com/api/mt/SendSMS?" + "APIKey="
					+ URLEncoder.encode(apiKey, "UTF-8") + "&senderid=" + URLEncoder.encode(senderId, "UTF-8")
					+ "&channel=" + URLEncoder.encode(channel, "UTF-8") + "&DCS=" + URLEncoder.encode(DCS, "UTF-8")
					+ "&flashsms=" + URLEncoder.encode(flashsms, "UTF-8") + "&number="
					+ URLEncoder.encode(mobile, "UTF-8") + "&text=" + URLEncoder.encode(msg, "UTF-8") + "&route="
					+ URLEncoder.encode(route, "UTF-8");

			URL url = new URL(requestUrl);
			HttpURLConnection uc = (HttpURLConnection) url.openConnection();

			System.out.println(uc.getResponseMessage());
			StringWriter writer = new StringWriter();
			IOUtils.copy(uc.getInputStream(), writer, StandardCharsets.UTF_8);
			String theString = writer.toString();
			uc.disconnect();
			System.out.println(theString);
			JsonObject jsonObject = new JsonParser().parse(theString).getAsJsonObject();
			if (jsonObject.get("ErrorCode").getAsString().equals("000")) {
				return null;
			} else {
				return jsonObject.get("ErrorMessage").getAsString();
			}

		} catch (Exception ex) {
			System.out.println(ex.getMessage());
			return SOMETHING_WENT_WRONG;
		}

	}

	public String sendEmail(String subject, String toEmail, String otp) {

		SimpleMailMessage msg = new SimpleMailMessage();
		msg.setTo(toEmail);
		msg.setFrom("noreply@flexipaisa.com");
		msg.setSubject("Account Activate");
		msg.setText(String.format(message, otp));

		javaMailSender.send(msg);
		return null;

	}

	public boolean sendOTP(String username, boolean isMobile, UserInfo userInfo) {
		String otp = getOTP(6);
		String isSend = null;
		try {
			if (isMobile) {
				isSend = sendOtp(username, otp);
			} else {
				isSend = sendEmail("Activate account", username, otp);
			}
			UserOtp userOtp = new UserOtp();
			userOtp.setOtp(otp);
			userOtp.setUserInfo(userInfo);
			userOtp.setValidFrom(new Timestamp(new Date().getTime()));
			userOtp.setValidTo(new Timestamp(new Date().getTime() + TimeUnit.MINUTES.toMillis(15)));
			userOtpJpaRepository.save(userOtp);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		if (null != isSend)
			throw new InternalServerError(isSend);

		return true;
	}

	public Long userKyc(UserKycRequest userKyc, UserInfo info) {
		UserKyc kyc = new UserKyc();
		kyc.setAadharCardNumber(userKyc.getAadharCardNumber());
		kyc.setImgURL(userKyc.getImgURL());
		kyc.setKycEmail(userKyc.getKycEmail());
		kyc.setKycName(userKyc.getKycName());
		kyc.setPanCardNumber(userKyc.getPanCardNumber());
		kyc.setUserInfo(info);
		UserKyc insertedRecord = userKycJpaRepository.save(kyc);

		if (insertedRecord == null || insertedRecord.getKycId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		return insertedRecord.getKycId();
	}

	public Long insertOrganizationDetails(OrganizationDetailDto organizationDetails, UserInfo info) {
		OrganizationDetails organizationDetail = new OrganizationDetails();
		organizationDetail.setFirmName(organizationDetails.getFirmName());
		organizationDetail.setFirmType(organizationDetails.getFirmType());
		organizationDetail.setOrgAadharCardNum(organizationDetails.getOrgAadharCardNum());
		organizationDetail.setOrgEmail(organizationDetails.getOrgEmail());
		organizationDetail.setUserInfo(info);

		organizationDetail = organizationDetailsJpaRepository.save(organizationDetail);
		if (organizationDetail == null || organizationDetail.getOrgId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		Order order = new Order();
		order.setAmount(organizationDetails.getAmount());
		order.setUserInfo(info);
		order.setOrderStatus(OrderStatus.INPROGRESS);
		order = orderJpaRepository.save(order);
		order.setOrganizationDetails(organizationDetail);
		order.setUserInfo(info);
		order = orderJpaRepository.save(order);

		if (order.getId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		return organizationDetail.getOrgId();
	}

	public Long insertSolePropretor(SoleProprietorDto soleProprietorDto, OrganizationDetails organizationDetails) {
		SoleProprietor sp = new SoleProprietor();
		sp.setSoleProprietorCertNumber(soleProprietorDto.getSoleProprietorCertNumber());
		sp.setSoleProprietorCertType(soleProprietorDto.getSoleProprietorCertType());
		sp.setSoleProprietorFirmAddress(soleProprietorDto.getSoleProprietorFirmAddress());
		sp.setSoleProprietorGSTNumber(soleProprietorDto.getSoleProprietorGSTNumber());
		sp.setSoleProprietorId(soleProprietorDto.getSoleProprietorId());
		sp.setSoleProprietorOtherAddress(soleProprietorDto.getSoleProprietorOtherAddress());
		sp.setOrganizationDetails(organizationDetails);
		sp = soleProprietorJpaRepository.save(sp);

		if (sp == null || sp.getSoleProprietorId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		return sp.getSoleProprietorId();
	}

	public Long insertPartnershipFirm(PartnershipFirmDto partnershipFirmDto, OrganizationDetails organizationDetails) {
		PartnershipFirm pf = new PartnershipFirm();
		pf.setNoOfPartners(partnershipFirmDto.getNoOfPartners());
		pf.setPartnershipCertNumber(partnershipFirmDto.getPartnershipCertNumber());
		pf.setPartnershipCertType(partnershipFirmDto.getPartnershipCertType());
		pf.setPartnershipEmailAddress(partnershipFirmDto.getPartnershipEmailAddress());
		pf.setPartnershipFirmAddress(partnershipFirmDto.getPartnershipFirmAddress());
		pf.setPartnershipGSTNumber(partnershipFirmDto.getPartnershipGSTNumber());
		pf.setPartnershipLandline(partnershipFirmDto.getPartnershipLandline());
		pf.setPartnershipPANNumber(partnershipFirmDto.getPartnershipPANNumber());
		pf.setPartnershipWebsite(partnershipFirmDto.getPartnershipWebsite());
		pf.setOrganizationDetails(organizationDetails);

		pf = partnershipFirmJpaRepository.save(pf);

		if (pf == null || pf.getPartnershipId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		return pf.getPartnershipId();
	}

	public Long insertLLP(LLPDto llpDto, OrganizationDetails organizationDetails) {
		LLP llp = new LLP();
		llp.setEmailOrWebsite(llpDto.getEmailOrWebsite());
		llp.setFirmAddress(llpDto.getFirmAddress());
		llp.setGstNumber(llpDto.getGstNumber());
		llp.setIsSigned(llpDto.getIsSigned());
		llp.setNoOfPartner(llpDto.getNoOfPartner());
		llp.setPanCard(llpDto.getPanCard());
		llp.setRegNumber(llpDto.getRegNumber());
		llp.setRegURL(llpDto.getRegURL());
		llp.setOrganizationDetails(organizationDetails);

		llp = llpJpaRepository.save(llp);

		if (llp == null || llp.getLlpId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		return llp.getLlpId();
	}

	public Long insertPvtPublicLtd(PvtPublicLtdDto pvtPublicLtdDto, OrganizationDetails organizationDetails) {
		PvtPublicLtd pvtPublicLtd = new PvtPublicLtd();
		pvtPublicLtd.setAoaNumber(pvtPublicLtdDto.getAoaNumber());
		pvtPublicLtd.setAoaURL(pvtPublicLtdDto.getAoaURL());
		pvtPublicLtd.setEmailOrWebsite(pvtPublicLtdDto.getEmailOrWebsite());
		pvtPublicLtd.setFirmAddress(pvtPublicLtdDto.getFirmAddress());
		pvtPublicLtd.setGstNumber(pvtPublicLtdDto.getGstNumber());
		pvtPublicLtd.setIsSigned(pvtPublicLtdDto.getIsSigned());
		pvtPublicLtd.setLandline(pvtPublicLtdDto.getLandline());
		pvtPublicLtd.setNoOfDirectors(pvtPublicLtd.getNoOfDirectors());
		pvtPublicLtd.setPanCard(pvtPublicLtdDto.getPanCard());
		pvtPublicLtd.setUinROCNumber(pvtPublicLtdDto.getUinROCNumber());
		pvtPublicLtd.setUinROCURL(pvtPublicLtdDto.getUinROCURL());
		pvtPublicLtd.setOrganizationDetails(organizationDetails);
		pvtPublicLtd = pvtPublicLtdJpaRepository.save(pvtPublicLtd);
		if (pvtPublicLtd == null || pvtPublicLtd.getPvtId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		return pvtPublicLtd.getPvtId();
	}

	public UserInfo findUserById(Long id) {
		UserInfo info = userInfoJpaRepository.findOne(id);
		return info;
	}

	public OrganizationDetails findOrgDetailById(Long id) {
		OrganizationDetails org = organizationDetailsJpaRepository.findOne(id);
		return org;
	}

	public Order findOrderByOrderId(Long orderId) {
		Order order = orderJpaRepository.findOne(orderId);
		return order;
	}

	public OrganizationDetails findOrgnizationDetailsByUserId(Long userId) {
		OrganizationDetails organizationDetails = organizationDetailsJpaRepository.findOne(userId);
		return organizationDetails;
	}

	public Long insertBusinessActivity(BusinessActivityDto businessActivityDto, UserInfo userInfo) {
		BusinessActivity businessActivity = new BusinessActivity();
		businessActivity.setAnnualTurnover(businessActivityDto.getAnnualTurnover());
		businessActivity.setBusinessYears(businessActivityDto.getBusinessYears());
		businessActivity.setDescription(businessActivityDto.getDescription());
		businessActivity.setElectricityBillNumber(businessActivityDto.getElectricityBillNumber());
		businessActivity.setElectricityBillUrl(businessActivityDto.getElectricityBillUrl());
		businessActivity.setPurposeOfLoan(businessActivityDto.getPurposeOfLoan());
		businessActivity.setTenure(businessActivityDto.getTenure());
		businessActivity.setUserInfo(userInfo);
		businessActivity = businessActivityJpaRepository.save(businessActivity);

		if (businessActivity == null || businessActivity.getId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		return businessActivity.getId();
	}

	public Long insertBankAccount(BankAccountDto bankAccountDto, UserInfo userInfo) {
		BankAccount bankAccount = new BankAccount();
		bankAccount.setAccountNumber(bankAccountDto.getAccountNumber());
		bankAccount.setAnyOtherBank(bankAccountDto.getAnyOtherBank());
		bankAccount.setBankName(bankAccountDto.getBankName());
		bankAccount.setBranch(bankAccountDto.getBranch());
		bankAccount.setId(bankAccountDto.getId());
		bankAccount.setIfscCode(bankAccountDto.getIfscCode());
		bankAccount.setNoOfSignatorries(bankAccountDto.getNoOfSignatorries());
		bankAccount.setUserInfo(userInfo);

		bankAccount = bankAccountJpaRepository.save(bankAccount);

		if (bankAccount == null || bankAccount.getId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		return bankAccount.getId();
	}

	public UserInfoDto findCompleteUserDataByMobileNumber(String username) {
		UserInfo userInfo = userInfoJpaRepository.findByMobileNumberOrEmail(username);
		if (userInfo == null)
			throw new ResourceNotFoundException("Username not found.");
		userInfo.getBankAccounts().size();
		userInfo.getBusinessActivity().size();
		userInfo.getOrganizationDetails().size();
		UserInfoDto userInfoDto = convertUserModelToDto(userInfo);
		return userInfoDto;
	}

	public List<UserInfoDto> getUserList() {
		List<UserInfo> userInfos = userInfoJpaRepository.findAll();
		userInfos.forEach(data -> {
			data.getBankAccounts().size();
			data.getBusinessActivity().size();
			data.getOrganizationDetails().size();
			data.getUserKyc();
		});
		List<UserInfoDto> userInfoDtos = new ArrayList<>();
		userInfos.forEach(data -> {
			UserInfoDto userInfoDto = convertUserModelToDto(data);
			userInfoDtos.add(userInfoDto);

		});

		return userInfoDtos;
	}

	private UserInfoDto convertUserModelToDto(UserInfo data) {
		UserInfoDto userInfoDto = new UserInfoDto();
		userInfoDto.setId(data.getId());
		userInfoDto.setEmail(data.getEmail());
		userInfoDto.setIsActive(data.getIsActive());
		data.setMobileNumber(data.getMobileNumber());
		userInfoDto.setName(data.getName());
		userInfoDto.setProfileURL(data.getProfileURL());

		Set<BankAccountDto> bankInfoDtos = new LinkedHashSet<>();
		data.getBankAccounts().forEach(bank -> {
			BankAccountDto accountDto = new BankAccountDto();
			accountDto.setAccountNumber(bank.getAccountNumber());
			accountDto.setAnyOtherBank(bank.getAnyOtherBank());
			accountDto.setBankName(bank.getBankName());
			accountDto.setBranch(bank.getBranch());
			accountDto.setId(bank.getId());
			accountDto.setIfscCode(bank.getIfscCode());
			accountDto.setNoOfSignatorries(bank.getNoOfSignatorries());
			bankInfoDtos.add(accountDto);
		});
		userInfoDto.setBankAccounts(bankInfoDtos);

		Set<BusinessActivityDto> businessActivityDtos = new LinkedHashSet<>();
		data.getBusinessActivity().forEach(bus -> {
			BusinessActivityDto businessActivityDto = new BusinessActivityDto();
			businessActivityDto.setAnnualTurnover(bus.getAnnualTurnover());
			businessActivityDto.setBusinessYears(bus.getBusinessYears());
			businessActivityDto.setDescription(bus.getDescription());
			businessActivityDto.setElectricityBillNumber(bus.getElectricityBillNumber());
			businessActivityDto.setElectricityBillUrl(bus.getElectricityBillUrl());
			businessActivityDto.setId(bus.getId());
			businessActivityDto.setPurposeOfLoan(bus.getPurposeOfLoan());
			businessActivityDto.setTenure(bus.getTenure());
			businessActivityDtos.add(businessActivityDto);
		});
		userInfoDto.setBusinessActivity(businessActivityDtos);

		Set<OrganizationDetailDto> organizationDetailDtos = new LinkedHashSet<>();
		data.getOrganizationDetails().forEach(org -> {
			OrganizationDetailDto organizationDetailDto = new OrganizationDetailDto();
			organizationDetailDto.setFirmName(org.getFirmName());
			organizationDetailDto.setFirmType(org.getFirmType());
			organizationDetailDto.setOrgEmail(org.getOrgEmail());
			organizationDetailDto.setOrgId(org.getOrgId());
			organizationDetailDto.setOrgAadharCardNum(organizationDetailDto.getOrgAadharCardNum());

			LLPDto llpDto = new LLPDto();
			LLP llp = org.getLlp();
			if (llp != null) {
				llpDto.setEmailOrWebsite(llp.getEmailOrWebsite());
				llpDto.setFirmAddress(llp.getFirmAddress());
				llpDto.setGstNumber(llp.getGstNumber());
				llpDto.setIsSigned(llp.getIsSigned());
				llpDto.setLandline(llp.getLandline());
				llpDto.setLlpId(llp.getLlpId());
				llpDto.setNoOfPartner(llp.getNoOfPartner());
				llpDto.setPanCard(llp.getPanCard());
				llpDto.setRegNumber(llp.getRegNumber());
				llpDto.setRegURL(llp.getRegURL());
				organizationDetailDto.setLlp(llpDto);
			}

			PartnershipFirm pf = org.getPartnershipFirm();
			if (pf != null) {
				PartnershipFirmDto partnershipFirmDto = new PartnershipFirmDto();
				partnershipFirmDto.setNoOfPartners(pf.getNoOfPartners());
				partnershipFirmDto.setPartnershipCertNumber(pf.getPartnershipCertNumber());
				partnershipFirmDto.setPartnershipCertType(pf.getPartnershipCertType());
				partnershipFirmDto.setPartnershipEmailAddress(pf.getPartnershipEmailAddress());
				partnershipFirmDto.setPartnershipFirmAddress(pf.getPartnershipFirmAddress());
				partnershipFirmDto.setPartnershipGSTNumber(pf.getPartnershipGSTNumber());
				partnershipFirmDto.setPartnershipId(pf.getPartnershipId());
				partnershipFirmDto.setPartnershipLandline(pf.getPartnershipLandline());
				partnershipFirmDto.setPartnershipPANNumber(pf.getPartnershipPANNumber());
				partnershipFirmDto.setPartnershipWebsite(pf.getPartnershipWebsite());
				organizationDetailDto.setPartnershipFirm(partnershipFirmDto);
			}

			SoleProprietorDto soleProprietorDto = new SoleProprietorDto();
			SoleProprietor sp = org.getSoleProprietor();
			if (sp != null) {
				soleProprietorDto.setSoleProprietorCertNumber(sp.getSoleProprietorCertNumber());
				soleProprietorDto.setSoleProprietorCertType(sp.getSoleProprietorCertType());
				soleProprietorDto.setSoleProprietorFirmAddress(sp.getSoleProprietorFirmAddress());
				soleProprietorDto.setSoleProprietorGSTNumber(sp.getSoleProprietorGSTNumber());
				soleProprietorDto.setSoleProprietorId(sp.getSoleProprietorId());
				soleProprietorDto.setSoleProprietorOtherAddress(sp.getSoleProprietorOtherAddress());
				organizationDetailDto.setSoleProprietor(soleProprietorDto);
			}
			PvtPublicLtdDto pvtPublicLtdDto = new PvtPublicLtdDto();
			PvtPublicLtd pl = org.getPvtPublicLtd();
			if (pl != null) {
				pvtPublicLtdDto.setAoaNumber(pl.getAoaNumber());
				pvtPublicLtdDto.setAoaURL(pl.getAoaURL());
				pvtPublicLtdDto.setEmailOrWebsite(pl.getEmailOrWebsite());
				pvtPublicLtdDto.setFirmAddress(pl.getFirmAddress());
				pvtPublicLtdDto.setGstNumber(pl.getGstNumber());
				pvtPublicLtdDto.setIsSigned(pl.getIsSigned());
				pvtPublicLtdDto.setLandline(pl.getLandline());
				pvtPublicLtdDto.setNoOfDirectors(pvtPublicLtdDto.getNoOfDirectors());
				pvtPublicLtdDto.setPanCard(pl.getPanCard());
				pvtPublicLtdDto.setPvtId(pl.getPvtId());
				pvtPublicLtdDto.setUinROCNumber(pl.getUinROCNumber());
				pvtPublicLtdDto.setUinROCURL(pl.getUinROCURL());
				organizationDetailDto.setPvtPublicLtd(pvtPublicLtdDto);
			}

			OrderDtoResponse orderDtoResponse = new OrderDtoResponse();
			Order order = org.getOrder();
			if (order != null) {
				orderDtoResponse.setComments(order.getComments());
				orderDtoResponse.setAmount(order.getAmount());
				orderDtoResponse.setESignUrl(order.geteSignUrl());
				orderDtoResponse.setId(order.getId());
				orderDtoResponse.setInterestRate(order.getInterestRate());
				orderDtoResponse.setOpenDate(order.getOpenDate());
				orderDtoResponse.setOrderStatus(order.getOrderStatus());
				orderDtoResponse.setOrderTime(order.getOrderTime());
				orderDtoResponse.setRefrenceId(order.getRefrenceId());

				Set<InterestCalculatorDto> dtoResponses = new LinkedHashSet<>();
				Double totalInterestAmount = 0.0;
				for (InterestCalculator in : order.getInterestCalculators()) {
					InterestCalculatorDto interestCalculatorDto = new InterestCalculatorDto();
					interestCalculatorDto.setDate(in.getDate());
					interestCalculatorDto.setId(in.getId());
					interestCalculatorDto.setInterestAmount(in.getInterestAmount());
					if (in.getInterestAmount() != null)
						if (in.getInterestAmount() != null)
							totalInterestAmount = totalInterestAmount + in.getInterestAmount();
					interestCalculatorDto.setTotalAmount(in.getTotalAmount());
					dtoResponses.add(interestCalculatorDto);
				}

				Set<PaidEmiDto> paidEmiDtos = new LinkedHashSet<>();
				Double totalPaidEmiAmount = 0.0;
				for (PaidEmi emi : order.getPaidEmis()) {
					PaidEmiDto paidEmiDto = new PaidEmiDto();
					paidEmiDto.setAmount(emi.getAmount());
					paidEmiDto.setId(emi.getId());
					paidEmiDto.setPaidDate(emi.getPaidDate().toLocalDateTime());
					paidEmiDto.setPaymentMethod(emi.getPaymentMethod());
					paidEmiDto.setStatus(emi.getStatus());
					paidEmiDto.setTransactionId(emi.getTransactionId());
					if (emi.getAmount() != null)
						totalPaidEmiAmount = totalPaidEmiAmount + emi.getAmount();
					paidEmiDtos.add(paidEmiDto);
				}
				if (order.getAmount() != null)
					orderDtoResponse.setCreditAmount((totalInterestAmount - totalPaidEmiAmount) + order.getAmount());
				else
					orderDtoResponse.setCreditAmount(0.0);

				Beneficiary beneficiary = order.getBeneficiary();
				BeneficiaryDto beneficiaryDto = new BeneficiaryDto();
				if (beneficiary != null) {
					beneficiaryDto.setAccountNumber(beneficiary.getAccountNumber());
					beneficiaryDto.setAmount(beneficiary.getAmount());
					beneficiaryDto.setBankName(beneficiary.getBankName());
					beneficiaryDto.setBranch(beneficiary.getBranch());
					beneficiaryDto.setId(beneficiary.getId());
					beneficiaryDto.setIfscCode(beneficiary.getIfscCode());
					beneficiaryDto.setPayeeName(beneficiary.getPayeeName());
					beneficiaryDto.setRegistrationNumber(beneficiary.getRegistrationNumber());
					beneficiaryDto.setType(beneficiary.getType());
					beneficiaryDto.setOrderId(order.getId());
					orderDtoResponse.setBeneficiaryDto(beneficiaryDto);
				}

				orderDtoResponse.setPaidEmiDtos(paidEmiDtos);
				orderDtoResponse.setInterestCalculators(dtoResponses);
				organizationDetailDto.setOrderDto(orderDtoResponse);
			}

			organizationDetailDtos.add(organizationDetailDto);
		});
		userInfoDto.setOrganizationDetails(organizationDetailDtos);

		UserKycDto userKycDto = new UserKycDto();
		UserKyc userKyc = data.getUserKyc();
		if (userKyc != null) {
			userKycDto.setAadharCardNumber(userKyc.getAadharCardNumber());
			userKycDto.setImgURL(userKyc.getImgURL());
			userKycDto.setKycEmail(userKyc.getKycEmail());
			userKycDto.setKycId(userKyc.getKycId());
			userKycDto.setKycName(userKyc.getKycName());
			userKycDto.setPanCardNumber(userKyc.getPanCardNumber());
			userInfoDto.setUserKyc(userKycDto);
		}
		return userInfoDto;
	}

	public boolean updateUserProfile(UserProfileRequest userProfileRequest, UserInfo userInfo) {
		userInfo.setProfileURL(userProfileRequest.getProfileURL());
		userInfo = userInfoJpaRepository.save(userInfo);
		if (userInfo == null)
			throw new InternalServerError(SOMETHING_WENT_WRONG);
		return userInfo == null;
	}

	public Boolean updateESignDocument(ESignUpload eSignUpload, UserInfo userInfo,
			OrganizationDetails organizationDetails) {
		Order order = organizationDetails.getOrder();
		order.seteSignUrl(eSignUpload.getUrl());
		order = orderJpaRepository.save(order);
		if (order == null)
			throw new InternalServerError(SOMETHING_WENT_WRONG);
		return order == null;
	}

	public Long updateOrderStatus(OrderDto orderDto, OrganizationDetails organizationDetails) {
		Order order = organizationDetails.getOrder();
		if (order.getUserInfo() == null && order.getOrganizationDetails() == null)
			throw new BadRequestException("Request can not process due to bad data.Please try again.");
		order.setOrderStatus(OrderStatus.valueOf(orderDto.getStatus()));
		order.setComments(orderDto.getComments());
		if (OrderStatus.valueOf(orderDto.getStatus()).equals(OrderStatus.INPROGRESS)) {
			order.setOpenDate(new Date());
		}
		order = orderJpaRepository.save(order);
		if (order.getId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);
		return order.getId();
	}

	public Pair<String, Long> updateOrder(OrderDto orderDto, OrganizationDetails organizationDetails) {
		String orderId = String.valueOf("FP").concat(String.valueOf(Instant.now().getEpochSecond()));
		Order order = organizationDetails.getOrder();
		order.setOrderStatus(OrderStatus.OPEN);
		if (order.getRefrenceId() == null) {
			order.setOrderTime(new Timestamp(new Date().getTime()));
			order.setRefrenceId(orderId);
		}

		order = orderJpaRepository.save(order);
		if (order.getId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);
		return Pair.of(order.getRefrenceId(), order.getId()) ;
	}

	public Long updateInterest(OrderDto orderDto, OrganizationDetails organizationDetails) {
		Order order = organizationDetails.getOrder();
		order.setInterestRate(orderDto.getInterestRate());
		order = orderJpaRepository.save(order);
		if (order.getId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);
		return order.getId();
	}

	public Long savePaidEmiData(PaidEmiDto paidEmiDto, Order order) {
		PaidEmi paidEmi = new PaidEmi();
		paidEmi.setAmount(paidEmiDto.getAmount());
		paidEmi.setPaidDate(Timestamp.valueOf(paidEmiDto.getPaidDate()));
		paidEmi.setPaymentMethod(paidEmiDto.getPaymentMethod());
		paidEmi.setStatus(paidEmiDto.getStatus());
		paidEmi.setTransactionId(paidEmiDto.getTransactionId());
		paidEmi.setOrder(order);
		paidEmi = paidEmiJpaRepository.save(paidEmi);

		if (paidEmi.getId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);

		Double totalAmount = order.getInterestCalculators().stream().mapToDouble(data -> data.getInterestAmount())
				.sum();
		totalAmount += order.getAmount();
		Double paidAmount = order.getPaidEmis().stream().mapToDouble(data -> data.getAmount()).sum();
		paidAmount += paidEmiDto.getAmount();

		if (totalAmount <= paidAmount) {
			order.setOrderStatus(OrderStatus.CLOSE);
			orderJpaRepository.save(order);
		}

		return paidEmi.getId();
	}

	public Long addBeneficiary(BeneficiaryDto beneficiaryDto, Order order) {
		Beneficiary beneficiary = new Beneficiary();
		beneficiary.setAccountNumber(beneficiaryDto.getAccountNumber());
		beneficiary.setAmount(beneficiaryDto.getAmount());
		beneficiary.setBankName(beneficiaryDto.getBankName());
		beneficiary.setBranch(beneficiaryDto.getBranch());
		beneficiary.setIfscCode(beneficiaryDto.getIfscCode());
		beneficiary.setPayeeName(beneficiaryDto.getPayeeName());
		beneficiary.setRegistrationNumber(beneficiaryDto.getRegistrationNumber());
		beneficiary.setType(beneficiaryDto.getType());
		beneficiary.setOrders(order);
		beneficiary = beneficiaryJpaRepository.save(beneficiary);

		if (beneficiary.getId() < 1)
			throw new InternalServerError(SOMETHING_WENT_WRONG);
		return beneficiary.getId();
	}

}