package com.opd.projects.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Medicine {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
private Integer medicineid;
	@NotBlank(message="name can not be blank")
private String medicinename;
	@NotBlank(message="Type can not be blank")
private String medicinetype;
	@NotBlank(message="Composition can not be blank")
private String composition;
	@NotBlank(message="Mfg can not be blank")
private String mfgdate;
	@NotBlank(message="Expiry can not be blank")
private String expdate;
	@Min(value=10,message="Minimum quantity should be 10")
private Integer stock;
	public Integer getMedicineid() {
		return medicineid;
	}
	public String getMedicinename() {
		return medicinename;
	}
	public String getMedicinetype() {
		return medicinetype;
	}
	public String getComposition() {
		return composition;
	}
	public String getMfgdate() {
		return mfgdate;
	}
	public String getExpdate() {
		return expdate;
	}
	public Integer getStock() {
		return stock;
	}
	public void setMedicineid(Integer medicineid) {
		this.medicineid = medicineid;
	}
	public void setMedicinename(String medicinename) {
		this.medicinename = medicinename;
	}
	public void setMedicinetype(String medicinetype) {
		this.medicinetype = medicinetype;
	}
	public void setComposition(String composition) {
		this.composition = composition;
	}
	public void setMfgdate(String mfgdate) {
		this.mfgdate = mfgdate;
	}
	public void setExpdate(String expdate) {
		this.expdate = expdate;
	}
	public void setStock(Integer stock) {
		this.stock = stock;
	}
	
	
}
