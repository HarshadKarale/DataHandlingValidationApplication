package com.example.dataHandlingValidation.Entities;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="Employee_Details")
@JacksonXmlRootElement(localName = "Employee_Details")
public class Employee {
	@Id
	@Column(name="Employee_Id")
	private int empId;
	@Column(name="Employee_Name")
	@Size(min=3, max = 20)
	private String empName;
	@Email(message="Invalid Email Format")
	@Column(name="Employee_Email")
	private String empEmail;
	@Column(name="Role")
	private String empRole;
	
	
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(int empId, String empName, String empEmail, String empRole) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empEmail = empEmail;
		this.empRole = empRole;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpEmail() {
		return empEmail;
	}
	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}
	public String getEmpRole() {
		return empRole;
	}
	public void setEmpRole(String empRole) {
		this.empRole = empRole;
	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + ", empEmail=" + empEmail + ", empRole=" + empRole
				+ "]";
	}
	
	
}
