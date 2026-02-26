package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.bean.StudentBean1;
import com.dao.StudentDao1;

@WebServlet("/StudentController1")
public class StudentController1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action=request.getParameter("action");
		if(action.equalsIgnoreCase("register"))
		{
			StudentBean1 s=new StudentBean1();
			s.setFname(request.getParameter("fname"));
			s.setLname(request.getParameter("lname"));
			s.setEmail(request.getParameter("email"));
			s.setMobile(Long.parseLong(request.getParameter("mobile")));
			s.setAddress(request.getParameter("address"));
			s.setPassword(request.getParameter("password"));
			StudentDao1.insertstudent(s);
			response.sendRedirect("display.jsp");
		}
		
		else if(action.equalsIgnoreCase("delete"))
		{
			int sid=Integer.parseInt(request.getParameter("sid"));
			StudentDao1.deleteStudent(sid);
			response.sendRedirect("display.jsp");
		}
	}
	

}
