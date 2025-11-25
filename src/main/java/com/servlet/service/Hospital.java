package com.servlet.service;


public class Hospital {
	
	private int hospitalCode;
	private String hospitalName;
	private String treatments;
	private String contactPerson;
	private long contactNumber;
	private String location ;
	public Hospital(int hospitalCode, String hospitalName, String treatments, String contactPerson,
			long contactNumber, String location) {
		super();
		this.hospitalCode = hospitalCode;
		this.hospitalName = hospitalName;
		this.treatments = treatments;
		this.contactPerson = contactPerson;
		this.contactNumber = contactNumber;
		this.location = location;
	}
	public int getHospitalCode() {
		return hospitalCode;
	}
	public String getHospitalName() {
		return hospitalName;
	}
	public String  getTreatments() {
		return treatments;
	}
	public String getContactPerson() {
		return contactPerson;
	}
	public long getContactNumber() {
		return contactNumber;
	}
	public String getLocation() {
		return location;
	}
	@Override
	public String toString() {
		return "Hospital [hospitalCode=" + hospitalCode + ", hospitalName=" + hospitalName + ", treatments="
				+ treatments + ", contactPerson=" + contactPerson + ", contactNumber=" + contactNumber
				+ ", location=" + location + "]";
	} 
}
