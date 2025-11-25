package com.servlet.service_implementation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.servlet.connector.ConnectionProvider;
import com.servlet.service.Hospital;
import com.servlet.service.HospitalServices;

public class Hospital_Services_Implementation implements HospitalServices{
	
	private Connection con=null;
	@Override
	public boolean validate(String username, String password) {
		con = ConnectionProvider.getConnection();
		String selectQuery = "select * from hospitaluser";
		ResultSet rs = null;
		boolean res = false;
		try {
			PreparedStatement pstmt = con.prepareStatement(selectQuery);
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				do {
					if(rs.getString(1).equalsIgnoreCase(username) && rs.getString(2).equals(password)){
						res = true ; 
						break;
					}
				}while(rs.next());
			}			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		System.out.println("User name "+username+" : password "+password);
		return res;
	}
	
	
	@Override
	public boolean insertData(int code, String name, String[] treatments,String cont_preson,Long contact_number,String location) {
		boolean res = false;
		
		con = ConnectionProvider.getConnection();
		String insertQuery = "insert into hospitalservice values(?,?,?,?,?,?)";
		String treatmentStr = String.join(",", treatments);
		try {
			PreparedStatement pstmt = con.prepareStatement(insertQuery);
			pstmt.setInt(1,code);
			pstmt.setString(2, name);
			pstmt.setString(3, treatmentStr);			
			pstmt.setString(4, cont_preson);
			pstmt.setLong(5, contact_number);
			pstmt.setString(6, location);
			int a = pstmt.executeUpdate();
			if(a>0) res =true;
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return res;
	}
	
	@Override
	public boolean validatePassword(String password, String repass) {
		boolean res = false;
		if(password.equals(repass)) {
			res = true;
		}		
		return res;
	}
	
	
	@Override
	public List<Hospital> searchByCode(int code){
		con = ConnectionProvider.getConnection();
		String selectQuery = "select * from hospitalService where hospitalcode=?";
		List<Hospital> list = new ArrayList<>();
		
		try {
			PreparedStatement pstmt = con.prepareStatement(selectQuery);
			pstmt.setInt(1, code);
			ResultSet rs = pstmt.executeQuery();
			if(rs.next()) {
				list.add(new Hospital(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getLong(5),rs.getString(6)));
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		
		return list;
	}
}