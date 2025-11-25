package com.servlet.details;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

import com.servlet.connector.ConnectionProvider;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/searchHospital")
public class SerachHospitalServlet extends HttpServlet {
	private static final long serialVersionUID = -6244050516538971737L;
	
	private Connection con;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		searchHospital(req, resp);
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		searchHospital(req, resp);
	}
	
	public void searchHospital(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		PrintWriter pw = resp.getWriter();
		con = ConnectionProvider.getConnection();
		String selectQuery = "select * from hospitalService";
		ResultSet rs = null;
		try {
		
			PreparedStatement pstmt = con.prepareStatement(selectQuery);
			System.out.println(con);
			rs = pstmt.executeQuery();
			ResultSetMetaData rsmd = rs.getMetaData();
				
			if(rs.next()) {
				pw.println("<html>");
				pw.println("<head><title>Hospital List</title></head>");
				pw.println("<body>");
				pw.println("<table border=\"2\">");
				pw.print("<h2>Hospital List with Treatment : </h2>");
				pw.println("<tr>");
				
				pw.println("<th>"+rsmd.getColumnName(2)+"</th>");
				pw.println("<th>"+rsmd.getColumnName(1)+"</th>");
				
				pw.println("</tr>");
				
				pw.println("<tr>");
				
				do {
					pw.println("<td>"+rs.getString(2)+"</td>");
					pw.println("<td>"+rs.getInt(1)+"</td>");
					pw.println("</tr>");
					
				}while(rs.next());
				
				
				
				pw.println("</table><br>");
				pw.print("<a href=\"welcome2.html\">Back to Menu</a>");
				pw.println("</body>");
				pw.println("</html>");
				
				
			}else {
				pw.println("<div style='position: absolute; top: 50px; width: 100%; text-align: center;'>");
				pw.println("<h2 style='color: red;'>Hospital Not There</h2>");
				pw.println("</div>");
				req.getRequestDispatcher("searchHospital.html").include(req, resp);		
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}	
}
