package com.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.ObjectInputFilter.Config;
import java.io.PrintWriter;
@WebServlet("/MyServlet2")
public class MyServlet2 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	ServletConfig config;
	String email,driver;
	ServletContext context;
	
	 	public void init(ServletConfig config) throws ServletException {
	 		System.out.println("Servlet Initilized");
	 		this.config=config;
	 		this.context=config.getServletContext();
	 	}
	
		protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			email=config.getInitParameter("email");
			System.out.println("Email : "+email);
			PrintWriter out = response.getWriter();
			out.println("Email : "+email);
			
			driver=context.getInitParameter("driver");
			System.out.println("Driver : "+driver );
			PrintWriter out1 = response.getWriter();
			out1.println("Driver : "+driver);
			
		}
		
		public void destroy() {
			System.out.println("Servlet Destroyed");
		}
	
}
