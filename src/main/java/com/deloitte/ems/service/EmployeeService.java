package com.deloitte.ems.service;

import com.deloitte.ems.dao.EmployeeDAO;
import com.deloitte.ems.dao.IEmployeeDAO;
import com.deloitte.ems.model.Employee;
import com.deloitte.ems.exceptions.EmsException;

public class EmployeeService implements IEmployeeService {

    private IEmployeeDAO employeeDAO;

    public EmployeeService() {
        // You can use dependency injection or instantiate directly
        this.employeeDAO = new EmployeeDAO();
    }

    @Override
    public int registerEmployee(Employee employee) throws EmsException {
        // Business logic can be added here (e.g., validation)
        return employeeDAO.registerEmployee(employee);
    }

    @Override
    public Employee login(String username, String password) throws EmsException {
        // Business logic can be added here (e.g., audit logging)
        return employeeDAO.login(username, password);
    }
}