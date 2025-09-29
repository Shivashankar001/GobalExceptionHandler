package com.SPM.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SPM.POJO.ProductDetails;
import com.SPM.Service.ProductService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
public class ProductController {
	@Autowired
	ProductService productService;
	
	@PostMapping("/add/product")
	public String addProduct(@Valid @RequestBody ProductDetails productDetails ) throws ClassNotFoundException {
		
		String result = productService.addProduct(productDetails);
		return result;
		
	}
	   
	// This is exception handles first ...if not it check in GlobalExceptionHandler
	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<?> handleNullPointerException(NullPointerException ab , HttpServletRequest reuest){
		return ResponseEntity.internalServerError().body("Error : from ProductController class ");
		
	}

}
