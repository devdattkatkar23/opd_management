package com.opd.projects.model;

import java.util.List;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderColumn;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Presciption {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Integer presciptionid;
	@NotBlank(message="Presciption date can not be Blank")
private String presciptiondate;
private Integer appointmentid;
@OneToMany(targetEntity=Dose.class,cascade=CascadeType.ALL)
@JoinColumn(name="presciptionid")
private List<Dose> doses;

@NotBlank(message="Instructions can not be Blank")
private String instructions;

public Integer getPresciptionid() {
	return presciptionid;
}

public String getPresciptiondate() {
	return presciptiondate;
}


public List<Dose> getDoses() {
	return doses;
}

public String getInstructions() {
	return instructions;
}

public void setPresciptionid(Integer presciptionid) {
	this.presciptionid = presciptionid;
}

public void setPresciptiondate(String presciptiondate) {
	this.presciptiondate = presciptiondate;
}

public void setAppointment(Integer appointment) {
	this.appointmentid = appointment;
}

public void setDoses(List<Dose> doses) {
	this.doses = doses;
}

public void setInstructions(String instructions) {
	this.instructions = instructions;
}

public Integer getAppointmentid() {
	return appointmentid;
}

public void setAppointmentid(Integer appointmentid) {
	this.appointmentid = appointmentid;
}


}
