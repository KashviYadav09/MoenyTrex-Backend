package com.univ.model;

public class LoginResponseModel 
{
  private String name;
  private String role;
  private String token;
  
public LoginResponseModel() {
	super();
	// TODO Auto-generated constructor stub
}

public LoginResponseModel(String name, String role, String token) {
	super();
	this.name = name;
	this.role = role;
	this.token = token;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getRole() {
	return role;
}

public void setRole(String role) {
	this.role = role;
}

public String getToken() {
	return token;
}

public void setToken(String token) {
	this.token = token;
}
}
