package com.SPM.Service;

import org.springframework.stereotype.Service;

import com.SPM.POJO.UserDetails;

import jakarta.validation.Valid;

@Service 
public class UserService {

	public String addUser(@Valid UserDetails userDetails) {
		
		
		return "User added";
		
	}
	
	

}
