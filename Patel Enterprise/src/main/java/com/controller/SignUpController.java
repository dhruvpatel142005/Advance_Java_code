package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.bean.EmpBean;
import com.dao.EmpDao;

@WebServlet("/SignUpController")
public class SignUpController extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action=request.getParameter("action");
		if(action.equalsIgnoreCase("SignUp"))
		{
			EmpBean e=new EmpBean();
			
			String fname=request.getParameter("fname");
			String lname=request.getParameter("lname");
			String email=request.getParameter("email");
			String mobile=request.getParameter("mobile");
			String address=request.getParameter("address");
			String password=request.getParameter("password");
			String confirmpassword=request.getParameter("confirmpassword");
			
			request.setAttribute("fname", fname);
			request.setAttribute("lname", lname);
			request.setAttribute("email", email);
			request.setAttribute("mobile", mobile);
			request.setAttribute("address", address);
			request.setAttribute("password", password);
			request.setAttribute("confirmpassword", confirmpassword);
			
		
		
			
			if(fname==null || fname.trim().isEmpty())
			{
				request.setAttribute("err", "Please Enter First Name");
				request.getRequestDispatcher("signup.jsp").forward(request, response);
				return;
			}
			if(lname==null || lname.trim().isEmpty())
			{
				request.setAttribute("err", "Please Enter Last Name");
				request.getRequestDispatcher("signup.jsp").forward(request, response);
				return;
			}
			if(email == null || email.trim().isEmpty()) {
			    request.setAttribute("err", "Please Enter Email Id");
			    request.getRequestDispatcher("signup.jsp").forward(request, response);
			    return;
			}

			if(!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
			    request.setAttribute("err", "Please Enter Email in Proper Format.");
			    request.getRequestDispatcher("signup.jsp").forward(request, response);
			    return;
			}
			if(address==null || address.isEmpty())
			{
				request.setAttribute("err", "Please Enter Address");
				request.getRequestDispatcher("signup.jsp").forward(request, response);
				return;
			}
			if(mobile == null || mobile.trim().isEmpty())
			{
			    request.setAttribute("err", "Please Enter Mobile Number.");
			    request.getRequestDispatcher("signup.jsp").forward(request, response);
			    return;
			}

			if(!mobile.matches("\\d{10}"))
			{
			    request.setAttribute("err", "Please Enter Valid Mobile Number.");
			    request.getRequestDispatcher("signup.jsp").forward(request, response);
			    return;
			}
			
			if(password==null || password.trim().isEmpty())
			{
				request.setAttribute("err", "Please Enter The Password.");
				request.getRequestDispatcher("signup.jsp").forward(request, response);
				return;
			}
			
			if(confirmpassword==null || confirmpassword.trim().isEmpty())
			{
				request.setAttribute("err", "Please Enter Confirm Password.");
				request.getRequestDispatcher("signup.jsp").forward(request, response);
				return;
			}
			
			if(password == null || password.length() <= 6)
			{
				request.setAttribute("err", "Password Must Be more than 6 characters. ");
				request.getRequestDispatcher("signup.jsp").forward(request, response);
				return;
			}
			
			if(!password.equals(confirmpassword))
			{
				request.setAttribute("err", "Password Cannot Match.");
				request.getRequestDispatcher("signup.jsp").forward(request, response);
				return;
			}
			
			e.setFname(fname);
			e.setLname(lname);
			e.setEmail(email);
			e.setMobile(Long.parseLong((mobile)));
			e.setAddress(address);
			e.setPassword(password);
			
			EmpDao.insertEmp(e);
			request.setAttribute("sucess", "User Registered Successfully");
			request.getRequestDispatcher("signup.jsp").forward(request, response);
		}
	}

}
