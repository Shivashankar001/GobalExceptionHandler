package com.SPM.Exception;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;

@ControllerAdvice
public class GobalExceptionHandler {
	
	// handling : MethodArgumentNotValidException
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> haldleMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request){
		List<FieldError> error=	ex.getFieldErrors();
		List<String> validateError=error.stream().map(e->e.getField() + ":"+ e.getDefaultMessage()).toList();
		return ResponseEntity.badRequest().body(validateError) ;
		
	}
	 
	// handling :StringIndexOutOfBoundsException
	@ExceptionHandler(StringIndexOutOfBoundsException.class)
	public ResponseEntity<?> handleStringIndexOutOfBoundsException(StringIndexOutOfBoundsException ab , HttpServletRequest reuest){
		String errorMessage="Invalid String index"+ab.getMessage();
		return ResponseEntity.badRequest().body(errorMessage);
		
	}
	
	// handling :NullPointerException
	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<?> handleNullPointerException(NullPointerException ab , HttpServletRequest reuest){
		return ResponseEntity.internalServerError().body("Error : from GobalExceptionHandler");
		
	}
	// handling :ClassNotFoundException
		@ExceptionHandler(ClassNotFoundException.class)
		public ResponseEntity<?> handleClassNotFoundException(ClassNotFoundException ab , HttpServletRequest reuest){
			return ResponseEntity.internalServerError().body("Error : please login after sometime");
			
		}
	//handling :Exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleException(Exception ab , HttpServletRequest reuest){
		return ResponseEntity.internalServerError().body("Error : 500 internalServerError");
		
	}
}
