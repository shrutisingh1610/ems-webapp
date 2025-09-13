package com.deloitte.ems.service;

import com.deloitte.ems.model.Expense;
import java.util.List;

public interface IExpenseService {
    int addExpense(Expense expense);
    List<Expense> getExpensesByUserId(int userId);
    boolean deleteExpense(int expenseId, int userId);
}