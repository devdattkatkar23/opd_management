package com.opd.projects.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.opd.projects.exception.ResourceNotFoundException;
import com.opd.projects.model.Patient;
import com.opd.projects.model.Presciption;
import com.opd.projects.repository.PresciptionRepository;

@Service
public class PresciptionServiceImpl implements PresciptionService{
    @Autowired
    @Qualifier("preRepo")
    private PresciptionRepository preRepo;
	@Override
	public Presciption insert(Presciption p) {
		// TODO Auto-generated method stub
		return preRepo.save(p);
	}

	@Override
	public Presciption Search(Integer pid) {
		 Presciption p=preRepo.findById(pid).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+pid));
		return p;
	}

	@Override
	public void delete(Integer pid) {
		 Presciption p=preRepo.findById(pid).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+pid));
		 preRepo.deleteById(pid);
	}

	@Override
	public Presciption update(Presciption p) {
		 Presciption oldp=preRepo.findById(p.getPresciptionid()).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+p.getPresciptionid()));
		 oldp.setDoses(p.getDoses());
		 oldp.setInstructions(p.getInstructions());
		 oldp.setPresciptiondate(p.getPresciptiondate());
		 return preRepo.save(oldp);
	}

	@Override
	public List<Presciption> getAll() {
		// TODO Auto-generated method stub
		return preRepo.findAll();
	}

}
