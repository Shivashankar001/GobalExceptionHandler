package com.SPM.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.SPM.POJO.UserDetails;
import com.SPM.Service.UserService;

import jakarta.validation.Valid;

@RestController
public class UserController {
	@Autowired
	UserService userService;
	@PostMapping("/add/user")
	public String addUser(@Valid @RequestBody UserDetails userDetails) {
		userService.addUser(userDetails);
		return null;
		
	}

}
