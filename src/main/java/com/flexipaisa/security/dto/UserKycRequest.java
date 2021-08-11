package com.flexipaisa.security.dto;

import lombok.Data;

@Data
public class UserKycRequest {
	private Long kycId;
	private Long userId;
	private String kycName;
	private String panCardNumber;
	private Long aadharCardNumber;
	private String kycEmail;
	private String imgURL;
}
