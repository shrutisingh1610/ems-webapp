package com.deloitte.ems.dao;

import com.deloitte.ems.model.Expense;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO implements IExpenseDAO {

    // Replace with your actual DB connection logic
    private Connection getConnection() throws SQLException {
        // Example: DriverManager.getConnection(...)
        // You should use a connection pool in production
        String url = "jdbc:mysql://localhost:3306/ems";
        String user = "root";
        String password = "root";
        return DriverManager.getConnection(url, user, password);
    }

    @Override
    public int addExpense(Expense expense) {
        int generatedId = -1;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(
                 QueryConstants.INSERT_EXPENSE, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDate(1, new java.sql.Date(expense.getExpenseDate().getTime()));
            ps.setString(2, expense.getExpenseType());
            ps.setString(3, expense.getExpenseDescription());
            ps.setDouble(4, expense.getAmount());
            ps.setInt(5, expense.getUserId());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        generatedId = rs.getInt(1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return generatedId;
    }

    @Override
    public List<Expense> getExpensesByUserId(int userId) {
        List<Expense> expenses = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(QueryConstants.SELECT_EXPENSES_BY_USER)) {

            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Expense expense = new Expense();
                    expense.setExpenseId(rs.getInt("expenseId"));
                    expense.setExpenseDate(rs.getDate("expenseDate"));
                    expense.setExpenseType(rs.getString("expenseType"));
                    expense.setExpenseDescription(rs.getString("expenseDescription"));
                    expense.setAmount(rs.getDouble("amount"));
                    expense.setUserId(userId);
                    expenses.add(expense);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return expenses;
    }

    @Override
    public boolean deleteExpense(int expenseId, int userId) {
        boolean deleted = false;
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(QueryConstants.DELETE_EXPENSE)) {

            ps.setInt(1, expenseId);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();
            deleted = rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle or log exception as needed
        }
        return deleted;
    }
}