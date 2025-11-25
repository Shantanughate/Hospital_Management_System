package com.servlet.details;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.servlet.service.Hospital;
import com.servlet.service_implementation.Hospital_Services_Implementation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/searchbycode")
public class SearcHospitalByCode extends HttpServlet {
	private static final long serialVersionUID = 5691263815831168980L;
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
		int code = Integer.parseInt(req.getParameter("code"));
		List<Hospital> HospitalList = new Hospital_Services_Implementation().searchByCode(code);
		if(!HospitalList.isEmpty()) {
			
				pw.println("<html>");
				pw.println("<head><title>Hospital List</title></head>");
				pw.println("<body>");
				pw.println("<div style='position: absolute; top: 50px; width: 100%; text-align: center;'>");
				
				for(Hospital hs : HospitalList) {
					
						pw.println("<h4>Code of Hospital : "+hs.getHospitalCode()+"</h4>");
						pw.println("<h4>Name of Hospital : "+hs.getHospitalName()+"</h4>");
						pw.println("<h4>List of Treatment : "+hs.getTreatments()+"</h4>");
						pw.println("<h4>Contact Person : "+hs.getContactPerson()+"</h4>");
						pw.println("<h4>Contact Number : "+hs.getContactNumber()+"</h4>");
						pw.println("<h4>Hospital Location : "+hs.getLocation()+"</h4>");
				}
				
				pw.println("</div>");
				pw.println("</body>");
				pw.println("</html>");
				req.getRequestDispatcher("searchbycode.html").include(req, resp);	
				pw.println("<div style='position: absolute; top: 500px; width: 100%; text-align: center;'>");
				pw.print("<a href=\"welcome2.html\">Back to Menu</a>");
				pw.print("</div>");		
		}
		else {
			pw.println("<div style='position: absolute; top: 50px; width: 100%; text-align: center;'>");
			pw.println("<h2 style='color: red;'>Hospital Not There</h2>");
			pw.println("</div>");
			req.getRequestDispatcher("searchHospital.html").include(req, resp);		
		}
		
	}
}
