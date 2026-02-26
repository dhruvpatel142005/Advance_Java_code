package com.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import java.io.IOException;

import com.bean.EmpBean;
import com.dao.EmpDao;

@WebFilter("/LogInController")
public class EmpFilter extends HttpFilter implements Filter {

	public void destroy() {
		System.out.println("Filter Destroyed.");
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
	
		if(!request.getParameter("email").equals(""))
		{
			if(!request.getParameter("password").equals(""))
			{
				EmpBean e=EmpDao.loginConnection(request.getParameter("email"));
				if(e!=null)
				{
					if(e.getPassword().equals(request.getParameter("password")))
					{
								request.setAttribute("e", e);
								chain.doFilter(request, response);
					}
					else
					{
						request.setAttribute("msg","Incorrect Password");
						request.getRequestDispatcher("login.jsp").forward(request, response);
						return;
					}
				}
				else
				{
					request.setAttribute("msg","Email Is Not Registered. ");
					request.getRequestDispatcher("login.jsp").forward(request, response);
					return;
				}
			}
			else
			{
				request.setAttribute("msg","Please Enter The Password");
				request.getRequestDispatcher("login.jsp").forward(request, response);
				return;
			}
		}
		else
		{
			request.setAttribute("msg","Please Enter The Email Id");
			request.getRequestDispatcher("login.jsp").forward(request, response);
			return;
		}
		
	}

	
	public void init(FilterConfig fConfig) throws ServletException {
		System.out.println("Filter Initilized.");
	}

}
