package com.univ.entity;

import com.univ.model.ExpenseLimiterModel;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity

public class ExpenseLimiter {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer limiterid;
	
	@Column(nullable= false)
	private String title;
	private Integer  limits;
	
	@OneToOne
	@JoinColumn(name="customerid")
	private Users user;

	public ExpenseLimiter(String title, Integer limits, Users user) {
		super();
		this.title = title;
		this.limits = limits;
		this.user = user;
	}

	public ExpenseLimiter() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Integer getLimiterid() {
		return limiterid;
	}

	public void setLimiterid(Integer limiterid) {
		this.limiterid = limiterid;
	}

	public String gettitle() {
		return title;
	}

	public void settitle(String title) {
		this.title = title;
	}

	public Integer getLimits() {
		return limits;
	}

	public void setLimits(Integer limits) {
		this.limits = limits;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}
	
	public ExpenseLimiter(ExpenseLimiterModel model)
	{
		this.title = model.getTitle();
		this.limits = model.getLimits();
		
	}
	
}
