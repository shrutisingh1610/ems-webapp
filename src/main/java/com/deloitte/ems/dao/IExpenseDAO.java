package com.deloitte.ems.dao;

import java.util.List;
import com.deloitte.ems.model.Expense;

public interface IExpenseDAO {
    int addExpense(Expense expense);
    List<Expense> getExpensesByUserId(int userId);
    boolean deleteExpense(int expenseId, int userId);
}
