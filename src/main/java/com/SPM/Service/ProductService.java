package com.SPM.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SPM.Entity.ProdudtDetailsEntity;
import com.SPM.POJO.ProductDetails;
import com.SPM.Repository.ProductRepository;

import jakarta.validation.Valid;

@Service
public class ProductService {
	@Autowired
	ProductRepository productRepository;

	/*
	 * If every thing goes smooth product added public String addProduct(@Valid
	 * ProductDetails productDetails) { ProdudtDetailsEntity productEntity = new
	 * ProdudtDetailsEntity(); productEntity.setId(productDetails.getId());
	 * productEntity.setName(productDetails.getName());
	 * productEntity.setPrice(productDetails.getPrice());
	 * productRepository.save(productEntity); return "Product added";
	 * 
	 * }
	 */

	// If Any Exceptions are triggering
	public String addProduct(@Valid ProductDetails productDetails) throws ClassNotFoundException {

		//StringIndexBounceException
		/*
		 * String name = productDetails.getName();
		 * System.out.println(name.charAt(50));
		 */

		//IndexOutOfBoundException
		/*
		 *  int prdId = productDetails.getId();
		 * System.out.println(prdId);
		 */
		
		// NullPointerException
		
		  String name = productDetails.getName();
		  String value = null;
		  value.toLowerCase();
		 
		
		//ClassNotFoundException
		Class.forName("abcd");

		return "added";

	}
}
