package com.flexipaisa.security.dto;

import java.util.Date;

import lombok.Data;

@Data
public class InterestCalculatorDto {
	private Long id;
	private Date date;
	private Double interestAmount;
	private Double totalAmount;
}
