package com.flexipaisa.security.dto;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Set;

import com.flexipaisa.security.model.OrderStatus;
import com.flexipaisa.security.model.UserInfo;

import lombok.Data;

@Data
public class OrderDtoResponse {
	private Long id;

	private UserInfo userInfo;

	private String refrenceId;
	private Timestamp orderTime;
	private String eSignUrl;
	private Long amount;

	private OrderStatus orderStatus;
	private String comments;
	private Double interestRate;

	private Set<InterestCalculatorDto> interestCalculators;
	private Set<PaidEmiDto> paidEmiDtos;

	private Date openDate;

	private Double creditAmount;
	
	private BeneficiaryDto beneficiaryDto;

}
