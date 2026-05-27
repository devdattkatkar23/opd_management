package com.opd.projects.dto;

public class LoginDto {
	private String username;
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	private String emailid;
	private String password;
	public String getEmailid() {
		return emailid;
	}
	public String getPassword() {
		return password;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
