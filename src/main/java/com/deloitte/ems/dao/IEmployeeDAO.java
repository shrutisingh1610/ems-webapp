package com.deloitte.ems.dao;

import com.deloitte.ems.model.Employee;
import com.deloitte.ems.exceptions.EmsException;

public interface IEmployeeDAO {
    int registerEmployee(Employee employee) throws EmsException;
    Employee login(String username, String password) throws EmsException;
}