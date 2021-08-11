package com.flexipaisa.security.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InternalServerError extends RuntimeException {
	String error;
}
