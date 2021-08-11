package com.flexipaisa.security.dto;

import lombok.Data;

@Data
public class SuccessResponse {
	private Long id;
	private boolean success;
	private String message;
}
