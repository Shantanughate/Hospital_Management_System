package com.servlet.user;

import java.io.IOException;
import java.io.PrintWriter;

import com.servlet.service_implementation.Hospital_Services_Implementation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/validate")
public class ValidatationServlet extends HttpServlet {

	private static final long serialVersionUID = -863675220257199477L;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);		
	}
	
	protected void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		PrintWriter pw = resp.getWriter();
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		Hospital_Services_Implementation hsi = new Hospital_Services_Implementation();
		if(hsi.validate(username, password)) {
			req.getRequestDispatcher("welcome2.html").forward(req, resp);			
		}
		else {
			pw.println("<div style='position: absolute; top: 50px; width: 100%; text-align: center;'>");
			pw.println("<h2 style='color: red;'>Login Failed / Invalid Credentials</h2>");
			pw.println("</div>");
			req.getRequestDispatcher("welcome.html").include(req, resp);		
		}
	}
}
