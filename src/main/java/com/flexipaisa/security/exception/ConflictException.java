package com.flexipaisa.security.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ConflictException extends RuntimeException {
	private static final long serialVersionUID = -5723705887716288827L;
	String error;
}
