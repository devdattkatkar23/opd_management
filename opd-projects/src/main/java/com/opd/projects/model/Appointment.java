package com.opd.projects.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Appointment {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Integer appointmentid;
	
private Integer patientid;
    @NotBlank(message="Complaints can not be Blank")
private String complaints;
    
    @NotBlank(message="Status can not be Blank")
    private String status;
    
    private  LocalDateTime appdate;
    
	public Integer getAppointmentid() {
		return appointmentid;
	}
	public Integer getPatientid() {
		return patientid;
	}
	public String getComplaints() {
		return complaints;
	}
	public void setAppointmentid(Integer appointmentid) {
		this.appointmentid = appointmentid;
	}
	public void setPatientid(Integer patientid) {
		this.patientid = patientid;
	}
	public void setComplaints(String complaints) {
		this.complaints = complaints;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getAppdate() {
		return appdate;
	}
	public void setAppdate(LocalDateTime appdate) {
		this.appdate = appdate;
	}
	
	
    

}
