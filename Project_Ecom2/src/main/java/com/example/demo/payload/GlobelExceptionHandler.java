package com.example.demo.payload;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobelExceptionHandler {

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<APIErr> ResourceNotFoundExceptionHandler(ResourceNotFoundException e) {
		APIErr err = new APIErr();
		err.setSuccess(false);
		err.getMessage();
		return new ResponseEntity<>(err,HttpStatus.OK);
	}

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> HandleMethodArgumentException (MethodArgumentNotValidException e) {
		
		Map<String, String> map = new HashMap<>();
		e.getBindingResult().getFieldErrors().forEach((err)->{
			
			map.put(err.getField(), err.getDefaultMessage());	
		});;
		
		return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
		
	}
	
}
