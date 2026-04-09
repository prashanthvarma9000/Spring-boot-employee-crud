package com.example.springboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmployeeExceptionHandler {
	
	@ExceptionHandler(value = EmployeeNotFoundException.class)
	public  ResponseEntity<EmployeeException>  handleEmployeeNotFoundException(EmployeeNotFoundException ex) {
		EmployeeException ee = new 
				EmployeeException(ex.getMessage(), 
						ex.getCause(),HttpStatus.NOT_FOUND);
		
		return new ResponseEntity<EmployeeException>(ee, HttpStatus.NOT_FOUND);
		
	}

}
