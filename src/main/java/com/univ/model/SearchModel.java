package com.univ.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class SearchModel {
	
  @NotEmpty(message="month cannot be empty")
  @NotNull(message="month cannot be null")
  private Integer month;
  
  @NotEmpty(message="year cannot be empty")
  @NotNull(message="year cannot be null")
  private Integer year;
  
  private String type;

  
public SearchModel() {
    
	// TODO Auto-generated constructor stub
}

public SearchModel(@NotEmpty(message = "month cannot be empty") @NotNull(message = "month cannot be null") Integer month,
@NotEmpty(message = "year cannot be empty") @NotNull(message = "year cannot be null") Integer year,
		String type) {
	super();
	this.month = month;
	this.year = year;
	this.type = type;
}


public Integer getMonth() {
	return month;
}

public void setMonth(Integer month) {
	this.month = month;
}

public Integer getYear() {
	return year;
}

public void setYear(Integer year) {
	this.year = year;
}

public String getType() {
	return type; 
}

public void setType(String type) {
	this.type = type;
}
}
