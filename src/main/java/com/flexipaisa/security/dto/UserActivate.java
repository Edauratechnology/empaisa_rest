package com.flexipaisa.security.dto;

@lombok.Data
public class UserActivate {
	private Long mobileNumber;
	private String email;
	private String otp;
}
