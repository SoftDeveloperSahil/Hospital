package com.hospital.exception_handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.hospital.dto.ResponseStructure;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(NoRecord.class)
	public ResponseEntity<ResponseStructure<String>> handleNoNoRecord(NoRecord noRecord){
		ResponseStructure<String> respon = new ResponseStructure<String>();
		respon.setStatusCode(HttpStatus.NOT_FOUND.value());
		respon.setMessage(noRecord.getMessage());
		respon.setData("Failure");
		
		return new ResponseEntity<ResponseStructure<String>>(respon,HttpStatus.NOT_FOUND);
	}
}
