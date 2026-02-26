package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.awt.Desktop.Action;
import java.io.IOException;

import com.bean.EmpBean;
import com.dao.EmpDao;

@WebServlet("/ProfileController")
public class ProfileController extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action =request.getParameter("action");
		
		if(action != null && action.equalsIgnoreCase("update"))
		{
			EmpBean e=new EmpBean();
			e.setEid(Integer.parseInt(request.getParameter("eid")));
            e.setFname(request.getParameter("fname"));
            e.setLname(request.getParameter("lname"));
            e.setEmail(request.getParameter("email"));
            e.setAddress(request.getParameter("address"));
            e.setMobile(Long.parseLong(request.getParameter("mobile")));
            
            EmpDao.updateData(e);
            request.getSession().setAttribute("e", e);
            response.sendRedirect("profile.jsp");
		}
	}

}
