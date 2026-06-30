package com.jsp.zkart.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//sare controllers ko monitor karo agar kahin excepiton aye to mujhe bhej de a
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler
	public ResponseEntity<String> handleCatgoryAlreadyExistsException(CategoryAlreadyExistsException e) {

		return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());

	}

	@ExceptionHandler
	public ResponseEntity<String> handleCategoryNotFoundException(CategoryNotFoundException e) {

		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());

	}

}