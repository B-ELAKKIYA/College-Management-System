package com.wipro.college.bean;

import java.util.Date;

public class CollegeBean {
	private String recordId ;
	private String studentName ;
	private String department;
	private String year;
	private Date admissionDate;
	private int age;
	private String remarks;
	
public CollegeBean(String recordId, String studentName, String department,String year, Date admissionDate, int age, String remarks) {
   this.recordId = recordId;
   this.studentName = studentName;
   this.department = department;
   this.year = year;
   this.admissionDate = admissionDate;
   this.age = age;
   this.remarks = remarks;
}

	public CollegeBean() {
}

	public String getRecordId() {
		return recordId;
	}
	public void setRecordId(String recordId) {
		this.recordId = recordId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public Date getAdmissionDate() {
		return admissionDate;
	}
	public void setAdmissionDate(Date admissionDate) {
		this.admissionDate = admissionDate;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	

}
