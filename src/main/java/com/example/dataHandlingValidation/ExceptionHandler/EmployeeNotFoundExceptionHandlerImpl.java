package com.example.dataHandlingValidation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmployeeNotFoundExceptionHandlerImpl {
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<Map<String, Object>> handleEmployeeNotFound(EmployeeNotFoundException ex){
		Map<String, Object> errorResponse=new HashMap<String, Object>();
		errorResponse.put("timestamp", LocalDateTime.now());
	    errorResponse.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
	    errorResponse.put("error", "Internal Server Error");
	    errorResponse.put("message", ex.getMessage());
		return new ResponseEntity<Map<String,Object>>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
