package com.deloitte.ems.dao;

import com.deloitte.ems.model.Employee;
import com.deloitte.ems.util.DBConnectionUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.deloitte.ems.exceptions.EmsException;

public class EmployeeDAO implements IEmployeeDAO, QueryConstants {

    @Override
    public int registerEmployee(Employee employee) throws EmsException {
        int generatedId = -1;
        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_EMPLOYEE, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, employee.getEmpName());
            ps.setString(2, employee.getEmpUsername());
            ps.setString(3, employee.getEmpPassword());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                generatedId = rs.getInt(1);
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new EmsException("Username already exists", e);
        }
        return generatedId;
    }

    @Override
    public Employee login(String username, String password) throws EmsException {
        Employee emp = null;
        try (Connection con = DBConnectionUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(LOGIN_EMPLOYEE)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                emp = new Employee();
                emp.setEmpId(rs.getInt("userId"));
                emp.setEmpName(rs.getString("name"));
                emp.setEmpUsername(rs.getString("username"));
                emp.setEmpPassword(rs.getString("password"));
            }
        } catch (SQLException | ClassNotFoundException e) {
            throw new EmsException("Error during login", e);
        }
        return emp;
    }
}