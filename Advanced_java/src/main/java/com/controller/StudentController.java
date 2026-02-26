package com.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import com.bean.StudentBean;
import com.dao.StudentDao;

@WebServlet("/StudentController")
public class StudentController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if(action.equalsIgnoreCase("register")) {

            StudentBean s = new StudentBean();
            s.setfname(request.getParameter("fname"));
            s.setlname(request.getParameter("lname"));
            s.setEmail(request.getParameter("email"));
            s.setAddress(request.getParameter("address"));
            s.setMobile(Long.parseLong(request.getParameter("mobile")));
            s.setPassword(request.getParameter("password"));

            StudentDao.insertstudent(s);
            response.sendRedirect("show.jsp");
        }
        
        else if(action.equalsIgnoreCase("delete"))
        {
        		int sid=Integer.parseInt(request.getParameter("sid"));
        		StudentDao.deleteStudent(sid);
        		response.sendRedirect("show.jsp");
        }
        
        else if (action.equalsIgnoreCase("edit"))
        {
        		int sid=Integer.parseInt(request.getParameter("sid"));
        		StudentBean s=StudentDao.getstudent(sid);
        		request.setAttribute("s",s);
        		request.getRequestDispatcher("update.jsp").forward(request, response);
        }
        if(action.equalsIgnoreCase("update")) {

            StudentBean s = new StudentBean();
            s.setSid(Integer.parseInt(request.getParameter("sid")));
            s.setfname(request.getParameter("fname"));
            s.setlname(request.getParameter("lname"));
            s.setEmail(request.getParameter("email"));
            s.setAddress(request.getParameter("address"));
            s.setMobile(Long.parseLong(request.getParameter("mobile")));
            
            StudentDao.updatestudent(s);
            response.sendRedirect("show.jsp");
        }
        
    }
}
