package com.listener;

import java.io.ObjectInputFilter.Config;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
public class MyListener implements ServletContextListener {
	
    public void contextInitialized(ServletContextEvent sce)  {
    	System.out.println("Listener Initilized.");
    		sce.getServletContext().getAttribute("counter");
    }
    public void contextDestroyed(ServletContextEvent sce)  {
      	System.out.println("Listener Destroyed.");
    		sce.getServletContext().getAttribute("counter");
    }
    
	
}
