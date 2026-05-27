package com.opd.projects.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.opd.projects.exception.ResourceNotFoundException;
import com.opd.projects.model.Appointment;
import com.opd.projects.repository.AppointmentRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService {
    @Autowired
    @Qualifier("appRepo")
    private AppointmentRepository appRepo;
	@Override
	public Appointment insert(Appointment p) {
		// TODO Auto-generated method stub
		return appRepo.save(p);
	}

	@Override
	public Appointment Search(Integer aid) {
		Appointment a=appRepo.findById(aid).orElseThrow(()-> new ResourceNotFoundException("Appointment not found with id"+aid));
		return a;
	}

	@Override
	public void delete(Integer aid) {
		Appointment a=appRepo.findById(aid).orElseThrow(()-> new ResourceNotFoundException("Appointment not found with id"+aid));
		appRepo.deleteById(aid);
	}

	@Override
	public Appointment update(Appointment p) {
		Appointment olda=appRepo.findById(p.getAppointmentid()).orElseThrow(()-> new ResourceNotFoundException("Appointment not found with id"+p.getAppointmentid()));
		olda.setComplaints(p.getComplaints());
		olda.setStatus(p.getStatus());	
		olda.setAppdate(p.getAppdate());
		return appRepo.save(olda);
	}

	@Override
	public List<Appointment> getAll() {
		// TODO Auto-generated method stub
		return appRepo.findAll();
	}

}
