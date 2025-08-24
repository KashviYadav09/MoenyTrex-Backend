package com.univ.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
public class UserModel 
{
//it take the data 
	
	@NotNull(message="Name can not be null")
	@NotEmpty(message="Name can not be empty")
    private String name;
	
	@NotNull(message="Email can not be null")
	@NotEmpty(message="Email can not be empty")
	@NotEmpty(message="Email pattern not correct")
    private String email;
	
	@NotNull(message="password can not be null")
	@NotEmpty(message="Email can not be empty")
    private String password;
  
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public UserModel(String name, String email, String password) {
	super();
	this.name = name;
	this.email = email;
	this.password = password;
}
public UserModel() {
	super();
	// TODO Auto-generated constructor stub
}
 
}
