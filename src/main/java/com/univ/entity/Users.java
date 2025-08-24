package com.univ.entity;

import java.util.Arrays;
import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.univ.model.UserModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Users implements UserDetails
{
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userid;
   
	@Column(nullable = false)
	private String name;
	
	@Column(nullable = false,unique = true)
	private String email;
	
	@Column(nullable = false)
	private String password;
	
	@Column(nullable = false)
	private String role;
	
	private Boolean status;

	public Users(String name, String email, String password, String role) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
	}
	
	public Users() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Users(Integer userid, String name, String email, String password, String role, Boolean status) {
		super();
		this.userid = userid;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.status = status;
	}

	public Integer getUserid() {
		return userid;
	}

	public void setUserid(Integer userid) {
		this.userid = userid;
	}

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

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public Users(UserModel model)
	{
		this.name = model.getName();
		this.email = model.getEmail();
		this.password = model.getPassword();
		this.status=true;
				
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		SimpleGrantedAuthority sga = new SimpleGrantedAuthority(role);
		return Arrays.asList(sga);
	}

	@Override
	public String getUsername() {
		return email;
	}

	public boolean getStatus() {
		// TODO Auto-generated method stub
		return false;
	}
	
}
