package com.sunbeam;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class CalServlet extends HttpServlet {
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
		int i = Integer.parseInt(req.getParameter("num1"));
		int j = Integer.parseInt(req.getParameter("num2"));
		String o = req.getParameter("op");
		
		int result = 0;
		
		switch(o) {
			case "+":
				result = i+j;
				break;
			
			case "-":
				result = i-j;
				break;
			
			case "*":
				result = i*j;
				break;
				
			case "/":
				result = i/j;
				break;
			
			case"%":
				result = i%j;
				break;
				
			default:
				res.getWriter().println("invalid case");
				
		}
		
		PrintWriter out = res.getWriter();
		out.println("Result : " + result);
	}
}
