package com.univ.entity;

import java.sql.Date;
import java.time.LocalDate;

import com.univ.model.TransactionModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
public class Transaction {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer transid;
	@Column(nullable = false)
	private String title;
	@Column(nullable = false)
	private LocalDate entrydate;
	@Column(nullable = false)
	private String type;
	@Column(nullable = false)
	private Float amount;
	private String description;
	private LocalDate created;
	private LocalDate updated;
	
	@ManyToOne
	@JoinColumn(name="customerid")
	private Users user;

	public Transaction(String title, LocalDate entrydate, String type, Float amount, String description,
			LocalDate created, LocalDate updated, Users user) {
		super();
		this.title = title;
		this.entrydate = entrydate;
		this.type = type;
		this.amount = amount;
		this.description = description;
		this.created = created;
		this.updated = updated;
		this.user = user;
	}

	public Integer getTransid() {
		return transid;
	}

	public void setTransid(Integer transid) {
		this.transid = transid;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public LocalDate getEntrydate() {
		return entrydate;
	}

	public void setEntrydate(LocalDate entrydate) {
		this.entrydate = entrydate;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Float getAmount() {
		return amount;
	}

	public void setAmount(Float amount) {
		this.amount = amount;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getCreated() {
		return created;
	}

	public void setCreated(LocalDate created) {
		this.created = created;
	}

	public LocalDate getUpdated() {
		return updated;
	}

	public void setUpdated(LocalDate updated) {
		this.updated = updated;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	public Transaction() {
		super();
	}

	public Transaction(TransactionModel model) {
		this.title = model.getTitle();
		this.type = model.getType();
		this.entrydate = model.getEntrydate();
		this.amount = model.getAmount();
		this.description=model.getDescription();
	}

	public void update(TransactionModel model) {
		this.title = model.getTitle();
		this.type = model.getType();
		this.entrydate = model.getEntrydate();
		this.amount = model.getAmount();
		this.description=model.getDescription();
		this.setUpdated(LocalDate.now());	
	}
} 