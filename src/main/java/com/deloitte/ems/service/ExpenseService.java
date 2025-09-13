package com.deloitte.ems.service;

import com.deloitte.ems.dao.ExpenseDAO;
import com.deloitte.ems.model.Expense;
import java.util.List;

public class ExpenseService implements IExpenseService {
    private ExpenseDAO expenseDAO = new ExpenseDAO();

    @Override
    public int addExpense(Expense expense) {
        return expenseDAO.addExpense(expense);
    }

    @Override
    public List<Expense> getExpensesByUserId(int userId) {
        return expenseDAO.getExpensesByUserId(userId);
    }

    @Override
    public boolean deleteExpense(int expenseId, int userId) {
        return expenseDAO.deleteExpense(expenseId, userId);
    }
}