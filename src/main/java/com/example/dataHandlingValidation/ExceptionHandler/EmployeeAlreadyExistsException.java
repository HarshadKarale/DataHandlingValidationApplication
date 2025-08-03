package com.example.dataHandlingValidation.ExceptionHandler;

public class EmployeeAlreadyExistsException extends RuntimeException{
	public EmployeeAlreadyExistsException(String message) {
		super(message);
	}
}
