package com.deloitte.ems.controllers;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.deloitte.ems.exceptions.EmsException;
import com.deloitte.ems.model.Employee;
import com.deloitte.ems.service.EmployeeService;

/**
 * Servlet implementation class RegisterServlet
 */
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        Employee emp = new Employee(null, name, username, password);
        EmployeeService service = new EmployeeService();

        try {
            int userId = service.registerEmployee(emp);
            request.setAttribute("userId", userId);
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } catch (EmsException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

}
