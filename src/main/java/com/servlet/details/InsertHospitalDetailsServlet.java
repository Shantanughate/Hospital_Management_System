package com.servlet.details;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import com.servlet.service_implementation.Hospital_Services_Implementation;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/insertHospital")
public class InsertHospitalDetailsServlet extends HttpServlet{
	private static final long serialVersionUID = -7824189447386229751L;
	private Connection con;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		insertHospital(req, resp);
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		insertHospital(req, resp);		
	}
	
	
	public void insertHospital(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		PrintWriter pw = resp.getWriter();
		
		int hospital_code = Integer.parseInt(req.getParameter("hospital_code"));
		String hospital_name = req.getParameter("hospital_name");
		String[] treatments = req.getParameterValues("treatments");
		String contact_person = req.getParameter("contact_name");
		long contact_number = Long.parseLong(req.getParameter("contact_number"));
		String location = req.getParameter("location");
		
		Hospital_Services_Implementation hsi = new Hospital_Services_Implementation();
		boolean res = hsi.insertData(hospital_code, hospital_name, treatments, contact_person, contact_number, location);
		pw.print("<html><head></head><body>");
		
		if(res) {
			pw.println("<div style='position: absolute; top: 50px; width: 100%; text-align: center;'>");
			pw.println("<h2 style='color: green;'>Hospital Registration Successfull..!!</h2>");
			pw.println("</div>");
			req.getRequestDispatcher("insertHospital.html").include(req, resp);		
		}
		else {
			pw.println("<div style='position: absolute; top: 50px; width: 100%; text-align: center;'>");
			pw.println("<h2 style='color: red;'>Something went wrong</h2>");
			pw.println("</div>");
			req.getRequestDispatcher("insertHospital.html").include(req, resp);		
		}
		
		pw.println("</body></html>");
	}	
}
