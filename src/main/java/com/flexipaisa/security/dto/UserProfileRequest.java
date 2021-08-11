package com.flexipaisa.security.dto;

import lombok.Data;

@Data
public class UserProfileRequest {
	private Long userId;
	private String profileURL;
}
