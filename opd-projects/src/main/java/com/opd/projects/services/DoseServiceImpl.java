package com.opd.projects.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.opd.projects.exception.ResourceNotFoundException;
import com.opd.projects.model.Dose;
import com.opd.projects.repository.DoseRepository;

@Service
public class DoseServiceImpl implements DoseService {
    @Autowired
    @Qualifier("doseRepo")
    private DoseRepository doseRepo;
	@Override
	public Dose insert(Dose p) {
		// TODO Auto-generated method stub
		return doseRepo.save(p);
	}

	@Override
	public Dose Search(Integer did) {
		Dose a=doseRepo.findById(did).orElseThrow(()-> new ResourceNotFoundException("Dose not found with id"+did));
		return a;
	}

	@Override
	public void delete(Integer did) {
		Dose a=doseRepo.findById(did).orElseThrow(()-> new ResourceNotFoundException("Dose not found with id"+did));
		doseRepo.deleteById(did);
	}

	@Override
	public Dose update(Dose p) {
		Dose oldd=doseRepo.findById(p.getDoseid()).orElseThrow(()-> new ResourceNotFoundException("Dose not found with id"+p.getDoseid()));
		oldd.setAfternoondose(p.getAfternoondose());
		oldd.setEveningdose(p.getEveningdose());
		oldd.setMorningdose(p.getMorningdose());
		oldd.setMedicinename(p.getMedicinename());
		oldd.setQuantity(p.getQuantity());
		oldd.setType(p.getType());
		return doseRepo.save(oldd);
	}

	@Override
	public List<Dose> getAll() {
		// TODO Auto-generated method stub
		return doseRepo.findAll();
	}

}
