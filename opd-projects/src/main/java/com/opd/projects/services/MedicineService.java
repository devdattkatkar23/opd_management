package com.opd.projects.services;

import java.util.List;

import com.opd.projects.model.Medicine;

public interface MedicineService {
	Medicine insert(Medicine p);
	Medicine Search(Integer pid);
	void delete(Integer pid);
	Medicine update(Medicine p);
	List<Medicine> getAll();
}
