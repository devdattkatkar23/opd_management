package com.opd.projects.services;

import java.util.List;

import com.opd.projects.model.Appointment;

public interface AppointmentService {
	Appointment insert(Appointment p);
	Appointment Search(Integer aid);
	void delete(Integer aid);
	Appointment update(Appointment p);
	List<Appointment> getAll();
}
