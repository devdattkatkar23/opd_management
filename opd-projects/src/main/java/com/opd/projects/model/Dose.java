package com.opd.projects.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Dose {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Integer doseid;
	@NotBlank(message="name can not be Balnk")
private String medicinename;
	@NotBlank(message="morningdose can not be Balnk")
private String morningdose;
	@NotBlank(message="afternoondose can not be Balnk")
private String afternoondose;
	@NotBlank(message="eveningdose can not be Balnk")
private String eveningdose;
	@Min(value=1,message="Minimum quantity should be 1")
private String quantity;
@ManyToOne(targetEntity=Presciption.class,cascade=CascadeType.ALL)
private Presciption presciption;
	@NotBlank(message="type can not be Balnk")
private String type;
	public Integer getDoseid() {
		return doseid;
	}
	public String getMedicinename() {
		return medicinename;
	}
	public String getMorningdose() {
		return morningdose;
	}
	public String getAfternoondose() {
		return afternoondose;
	}
	public String getEveningdose() {
		return eveningdose;
	}
	public String getQuantity() {
		return quantity;
	}
	public String getType() {
		return type;
	}
	public void setDoseid(Integer doseid) {
		this.doseid = doseid;
	}
	public void setMedicinename(String medicinename) {
		this.medicinename = medicinename;
	}
	public void setMorningdose(String morningdose) {
		this.morningdose = morningdose;
	}
	public void setAfternoondose(String afternoondose) {
		this.afternoondose = afternoondose;
	}
	public void setEveningdose(String eveningdose) {
		this.eveningdose = eveningdose;
	}
	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Presciption getPresciption() {
		return presciption;
	}
	public void setPresciption(Presciption presciption) {
		this.presciption = presciption;
	}
	


}
