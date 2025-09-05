package com.ahmed.to_do_app.errorhandling;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalError {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handelValidationError(MethodArgumentNotValidException ex){
		Map<String, String> errors = ex.getBindingResult().getFieldErrors().stream()
				.collect(
						Collectors.toMap(FieldError::getField, fieldError -> fieldError.getDefaultMessage() == null ? "invalid value" : fieldError.getDefaultMessage())
				);
		return ResponseEntity.status(400).body(errors);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handelError(Exception ex){
		Map<String, String> errors = new HashMap<>();
		errors.put("error", ex.getMessage());
		return ResponseEntity.status(500).body(errors);
	}

	@ExceptionHandler(RuntimeException.class)
	public ResponseEntity<?> handelRuntimeException(RuntimeException ex){
		Map<String, String> errors = new HashMap<>();
		errors.put("error", ex.getMessage());
		return ResponseEntity.status(500).body(errors);
	}
}
