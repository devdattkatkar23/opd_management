package com.opd.projects.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.opd.projects.exception.ResourceNotFoundException;
import com.opd.projects.model.Medicine;
import com.opd.projects.repository.MedicineRepository;

@Service
public class MedicineServiceImpl implements MedicineService {
    @Autowired
    @Qualifier("medRepo")
    private MedicineRepository medRepo;
	@Override
	public Medicine insert(Medicine p) {
		// TODO Auto-generated method stub
		return medRepo.save(p);
	}

	@Override
	public Medicine Search(Integer pid) {
		 Medicine p=medRepo.findById(pid).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+pid));
		return p;
	}

	@Override
	public void delete(Integer pid) {
		 Medicine p=medRepo.findById(pid).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+pid));
		medRepo.deleteById(pid);
	}

	@Override
	public Medicine update(Medicine p) {
		 Medicine oldm=medRepo.findById(p.getMedicineid()).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+p.getMedicineid()));
		 oldm.setMedicinename(p.getMedicinename());
		 oldm.setMedicinetype(p.getMedicinetype());
		 oldm.setMfgdate(p.getMfgdate());
		 oldm.setComposition(p.getComposition());
		 oldm.setExpdate(p.getExpdate());
		 oldm.setStock(p.getStock());
		 return medRepo.save(oldm);
	}

	@Override
	public List<Medicine> getAll() {
		// TODO Auto-generated method stub
		return medRepo.findAll();
	}

}
