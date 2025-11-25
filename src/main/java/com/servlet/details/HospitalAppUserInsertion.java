package com.servlet.details;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.servlet.connector.ConnectionProvider;
import com.servlet.service_implementation.Hospital_Services_Implementation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/userDetails")
public class HospitalAppUserInsertion extends HttpServlet {
	
	private Connection con;
	private static final long serialVersionUID = -2791982705336842227L;
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		insertUserDetails(req, resp);
	}
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		insertUserDetails(req, resp);
	}
	
	public void insertUserDetails(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		PrintWriter pw = resp.getWriter();
		
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		String repass = req.getParameter("re-enter");		
		
		con = ConnectionProvider.getConnection();
		String insertQuery = "insert into hospitaluser values(?,?)";
		
		
		try {
			pw.print("<html> <head></head><body>");
			
			if(new Hospital_Services_Implementation().validatePassword(password, repass)) {
				PreparedStatement pstmt = con.prepareStatement(insertQuery);
				pstmt.setString(1,username);
				pstmt.setString(2,password);
				int a = pstmt.executeUpdate();
				if(a!=0) {
					pw.println("<div style='position: absolute; top: 50px; width: 100%; text-align: center;'>");
					pw.println("<h2 style='color: red;'>Account Created Successfully..!!</h2>");
					pw.println("</div>");
					pw.println("<div style='position: absolute; top: 100px; width: 100%; text-align: center;'>");
					pw.print("<a href=\"welcome.html\">Continue to Login</a>");
					pw.print("</div>");
					req.getRequestDispatcher("signup.html").include(req, resp);
					
				}
			}
			else {
				pw.println("<div style='position: absolute; top: 50px; width: 100%; text-align: center;'>");
				pw.println("<h2 style='color: red;'>Password Missmatch</h2>");
				pw.println("</div>");
				req.getRequestDispatcher("signup.html").include(req, resp);
			}
			
			pw.println("</body></html>");
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
