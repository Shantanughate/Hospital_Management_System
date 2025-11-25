package com.servlet.service;

import java.util.List;

public interface HospitalServices {
	
	
	public abstract boolean validate(String username,String password);
	
	public abstract boolean insertData(int code, String name, String[] treatments,String cont_preson,Long contact_number,String location);
	
	public abstract boolean validatePassword(String password, String repass); 
	
	public abstract List<Hospital> searchByCode(int hospitalCode);
	
	
	
}
