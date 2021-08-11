package com.flexipaisa.security.dto;

import lombok.Data;

@Data
public class SendOtp {
	private String mobileNumber;
	private String email;
}
