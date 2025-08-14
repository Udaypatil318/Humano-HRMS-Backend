package com.humano.configservice.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.humano.ampojo.dto.ErrorResponseEntity;

@RestControllerAdvice
public class RestResponseEntityExceptionHandlerConfig extends ResponseEntityExceptionHandler {
	private static final int PRECONDITION_FAILED = 412;

	@ExceptionHandler(DataValidationException.class)
	public ResponseEntity<ErrorResponseEntity> handleDataValidationException(DataValidationException exception) {

		ErrorResponseEntity message = new ErrorResponseEntity(PRECONDITION_FAILED, exception.getMessage());

		return new ResponseEntity<ErrorResponseEntity>(message, HttpStatus.PRECONDITION_FAILED);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<?> handleAccessDeniedException(AccessDeniedException ex) {

		Map<String, Object> responseBody = new HashMap<String, Object>();
		responseBody.put("errorCode", 403);
		responseBody.put("errorMessage", "Access denied.");
		return new ResponseEntity<>(responseBody, HttpStatus.FORBIDDEN);

	}

	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<?> handleUserAuthenticationException(AuthenticationException ex) {

		Map<String, Object> responseBody = new HashMap<String, Object>();
		responseBody.put("errorCode", 401);
		responseBody.put("errorMessage", "Unauthorized");
		return new ResponseEntity<>(responseBody, HttpStatus.UNAUTHORIZED);
	}

}