package com.deloitte.ems.model;

import java.util.Date;

public class Expense {
	private Integer expenseId;
	private Date expenseDate;
	private String expenseType;
	private String expenseDescription;
	private Double amount;
	private Integer userId;
	
	public Expense() {
		
	}

	public Expense(Integer expenseId, Date expenseDate, String expenseType, String expenseDescription, Double amount,
			Integer userId) {
		super();
		this.expenseId = expenseId;
		this.expenseDate = expenseDate;
		this.expenseType = expenseType;
		this.expenseDescription = expenseDescription;
		this.amount = amount;
		this.userId = userId;
	}

	public Expense(Date expenseDate, String expenseType, String expenseDescription, Double amount, Integer userId) {
		super();
		this.expenseDate = expenseDate;
		this.expenseType = expenseType;
		this.expenseDescription = expenseDescription;
		this.amount = amount;
		this.userId = userId;
	}

	public Integer getExpenseId() {
		return expenseId;
	}

	public void setExpenseId(Integer expenseId) {
		this.expenseId = expenseId;
	}

	public Date getExpenseDate() {
		return expenseDate;
	}

	public void setExpenseDate(Date expenseDate) {
		this.expenseDate = expenseDate;
	}

	public String getExpenseType() {
		return expenseType;
	}

	public void setExpenseType(String expenseType) {
		this.expenseType = expenseType;
	}

	public String getExpenseDescription() {
		return expenseDescription;
	}

	public void setExpenseDescription(String expenseDescription) {
		this.expenseDescription = expenseDescription;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	@Override
	public String toString() {
		return "Expense [expenseId=" + expenseId + ", expenseDate=" + expenseDate + ", expenseType=" + expenseType
				+ ", expenseDescription=" + expenseDescription + ", amount=" + amount + ", userId=" + userId + "]";
	}
}
