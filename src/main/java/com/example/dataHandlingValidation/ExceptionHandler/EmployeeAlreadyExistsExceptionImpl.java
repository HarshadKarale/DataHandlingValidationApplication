package com.example.dataHandlingValidation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmployeeAlreadyExistsExceptionImpl {
	@ExceptionHandler(EmployeeAlreadyExistsException.class)
	public ResponseEntity<Map<String, Object>> handleEmployeeAlreadyExists(EmployeeAlreadyExistsException ex){
		HashMap<String, Object> hs=new HashMap<>();
		hs.put("Message", ex.getMessage());																													
		return new ResponseEntity<Map<String,Object>>(hs, HttpStatus.OK);
	}
}
