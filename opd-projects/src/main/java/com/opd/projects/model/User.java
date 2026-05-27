package com.opd.projects.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class User {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Integer userid;
	@NotBlank(message="username can not be Blank")
private String username;
	@NotBlank(message="emailid can not be Blank")
private String emailid;
	@NotBlank(message="username can not be Blank")
private String password;
	@NotBlank(message="role can not be Blank")
private String role;
	public Integer getUserid() {
		return userid;
	}
	public String getUsername() {
		return username;
	}
	public String getEmailid() {
		return emailid;
	}
	public String getPassword() {
		return password;
	}
	public String getRole() {
		return role;
	}
	public void setUserid(Integer userid) {
		this.userid = userid;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
	

}
