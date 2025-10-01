package com.sritech.hnk.LoginForm;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UserLogin extends HttpServlet  {
	
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println("<h1> user login validation </h1>");
		
		String UserId = request.getParameter("uid");
		String Password = request.getParameter("pwd");
	
		
	if(UserId.equalsIgnoreCase("hnk")&& Password.equalsIgnoreCase("7503"))	
	{
		out.println(" <h1>Valid<h1>" );
	}
	else
	{
		out.println(" <h1>In-valid <h1>" );
	}
		
	}
// note: first in tamcast  "http:localhost:8080/UserloginForms/Userloginform.html
	
}
