package com.flexipaisa.security.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.flexipaisa.security.dto.ErrorResponse;
import com.flexipaisa.security.exception.BadRequestException;
import com.flexipaisa.security.exception.ConflictException;
import com.flexipaisa.security.exception.InternalServerError;
import com.flexipaisa.security.exception.ResourceNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(ConflictException.class)
	public ResponseEntity<ErrorResponse> handleConflictException(ConflictException ex) {
		return new ResponseEntity<ErrorResponse>(new ErrorResponse(409, ex.getError()), HttpStatus.CONFLICT);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex) {
		return new ResponseEntity<ErrorResponse>(new ErrorResponse(404, ex.getError()), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(InternalServerError.class)
	public ResponseEntity<ErrorResponse> handleInternalServerError(InternalServerError ex) {
		return new ResponseEntity<ErrorResponse>(new ErrorResponse(404, ex.getError()), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException ex) {
		return new ResponseEntity<ErrorResponse>(new ErrorResponse(404, ex.getError()), HttpStatus.BAD_REQUEST);
	}

}
