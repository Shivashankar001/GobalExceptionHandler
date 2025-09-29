package com.SPM.POJO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserDetails {
	
	@Min(value=0 ,message="userId can not be negative")
	@NotNull(message="userId can not be null")
	private int userId;
	@NotBlank(message="userName can not be blank")
	private String userName;
	@NotBlank(message="password can not be blank")
	private String password;
	@Email(message="Ivalid email formate")
	private String emailId;
	@NotBlank(message="mobileNumber can not be blank")
	private String mobileNumber;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public UserDetails(
			@Min(value = 0, message = "userId can not be negative") @NotNull(message = "userId can not be null") int userId,
			@NotBlank(message = "userName can not be blank") String userName,
			@NotBlank(message = "password can not be blank") String password,
			@Email(message = "Ivalid email formate") String emailId,
			@NotBlank(message = "mobileNumber can not be blank") String mobileNumber) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.password = password;
		this.emailId = emailId;
		this.mobileNumber = mobileNumber;
	}
	public UserDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
