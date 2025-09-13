package com.deloitte.ems.dao;

public interface QueryConstants {
    String INSERT_EMPLOYEE = "INSERT INTO ems_data (name, username, password) VALUES (?, ?, ?)";
    String LOGIN_EMPLOYEE = "SELECT userId, name, username, password FROM ems_data WHERE username=? AND password=?";
	String INSERT_EXPENSE = "INSERT INTO expense_master (expenseDate, expenseType, expenseDescription, amount, userId) VALUES (?, ?, ?, ?, ?)";
	String SELECT_EXPENSES_BY_USER = "SELECT expenseId, expenseDate, expenseType, expenseDescription, amount FROM expense_master WHERE userId=?";
	String DELETE_EXPENSE = "DELETE FROM expense_master WHERE expenseId=? AND userId=?";
}