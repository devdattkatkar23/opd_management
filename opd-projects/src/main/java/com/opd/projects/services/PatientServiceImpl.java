package com.opd.projects.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.opd.projects.exception.ResourceNotFoundException;
import com.opd.projects.model.Patient;
import com.opd.projects.repository.PatientRepository;

@Service
public class PatientServiceImpl implements PatientService{
    @Autowired
    @Qualifier("patRepo")
    private PatientRepository patRepo;
	@Override
	public Patient insert(Patient p) {
		// TODO Auto-generated method stub
		return patRepo.save(p);
	}

	@Override
	public Patient Search(Integer pid) {
	    Patient p=patRepo.findById(pid).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+pid));
		return p;
	}

	@Override
	public void delete(Integer pid) {
		 Patient p=patRepo.findById(pid).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+pid));
		 patRepo.deleteById(pid);
	}

	@Override
	public Patient update(Patient p) {
		 Patient oldp=patRepo.findById(p.getPatientid()).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+p.getPatientid()));
		 oldp.setAddress(p.getAddress());
		 oldp.setAge(p.getAge());
		 oldp.setContactno(p.getContactno());
		 oldp.setGender(p.getGender());
		 oldp.setName(p.getName());
		return patRepo.save(oldp);
	}

	@Override
	public List<Patient> getAll() {
		
		return patRepo.findAll();
	}

	@Override
	public Patient searchnm(String name) {
		
		return patRepo.findByName(name);
	}

	@Override
	public Patient getById(Integer pid) {
		// TODO Auto-generated method stub
		 Patient p=patRepo.findById(pid).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+pid));
			return p;
	}

}
