package com.flexipaisa.security.dto;

import lombok.Data;

@Data
public class OrderDto {
	private Long userId;
	private Long orgId;
	private String comments;
	private String status;
	private Double interestRate;
}
