package com.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
@WebServlet("/MyServlet1")
public class MyServlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	ServletConfig config;
	String name,address;
	ServletContext context;
	
	public void init(ServletConfig config) throws ServletException {
		System.out.println("Servlet Initilized.");
		this.config=config;
		this.context=config.getServletContext();
	}
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		name=config.getInitParameter("name");
		System.out.println("Name : "+name);
		PrintWriter out=response.getWriter();
		out.println("Name : "+name);
		
		address=context.getInitParameter("address");
		System.out.println("Address : "+address);
		PrintWriter out1=response.getWriter();
		out1.println("Address : "+address);
	}

	public void destroy() {
		System.out.println("Servlet Destroyed.");
	}
}
