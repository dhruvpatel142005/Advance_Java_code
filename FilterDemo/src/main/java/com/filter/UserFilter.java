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

import com.bean.UserBean;
import com.dao.UserDao;
@WebFilter("/UserFilter")
public class UserFilter extends HttpFilter implements Filter {
	
	public void destroy() {
		System.out.println("Filter Destroyed.");
	}
	
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		if(!request.getParameter("uname").equals(""))
		{
			if(!request.getParameter("password").equals(""))
			{
				UserBean u=UserDao.loginuser(request.getParameter("uname"));
				if(u!=null)
				{
					if(u.getPassword().equals(request.getParameter("password")))
					{
						request.setAttribute("u",u);
						chain.doFilter(request, response);
					}
					else 
					{
						request.setAttribute("msg", "Incorrect Password");
						request.getRequestDispatcher("insert.jsp").forward(request, response);
					}
				}
				else
				{
					request.setAttribute("msg", "Incorrect Username");
					request.getRequestDispatcher("insert.jsp").forward(request, response);
				}
			}
			else
			{

				request.setAttribute("msg", "Please Enter Password");
				request.getRequestDispatcher("insert.jsp").forward(request, response);
			}
		}
		else
		{
			request.setAttribute("msg", "Please Enter Username");
			request.getRequestDispatcher("insert.jsp").forward(request, response);
		}
		
		
	}

	
	public void init(FilterConfig fConfig) throws ServletException {
		System.out.println("Filter initilized.");
	}

}
