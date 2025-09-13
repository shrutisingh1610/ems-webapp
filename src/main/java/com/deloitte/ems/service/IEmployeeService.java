package com.deloitte.ems.service;

import com.deloitte.ems.model.Employee;
import com.deloitte.ems.exceptions.EmsException;

public interface IEmployeeService {
    int registerEmployee(Employee employee) throws EmsException;
    Employee login(String username, String password) throws EmsException;
}