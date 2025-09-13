package com.deloitte.ems.controllers;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout")

public class LogoutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    HttpSession session = request.getSession(false);
	    if (session != null) {
	        session.invalidate();
	    }
	    // Redirect to login page with a message
	    request.getSession(true).setAttribute("logoutMessage", "Logged out successfully");
	    response.sendRedirect("index.jsp");
	    //response.sendRedirect("index.jsp?message=Logged+out+successfully");
	    //response.sendRedirect(request.getContextPath() + "/index.jsp?message=Logged+out+successfully");
	}
}
