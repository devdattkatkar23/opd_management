package com.opd.projects.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
public class Patient {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private int patientid;
	@NotBlank(message="Name can not be Blank")
	@Pattern(regexp="^[a-zA-Z/s]{3,}$",message="Invalid name provide")
private String name;
	@NotBlank(message="Gender can not be Blank")
private String gender;
	@Min(value=0, message="Age should be greater than 0")
private int age;
	@NotBlank(message="Contact No can not be Blank")
	private String contactno;
	@NotBlank(message="Contact can not be Blank")
private String address;
	public int getPatientid() {
		return patientid;
	}
	public String getName() {
		return name;
	}
	public String getGender() {
		return gender;
	}
	public int getAge() {
		return age;
	}
	public String getContactno() {
		return contactno;
	}
	public String getAddress() {
		return address;
	}
	public void setPatientid(int patientid) {
		this.patientid = patientid;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void setContactno(String contactno) {
		this.contactno = contactno;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
}
