package com.opd.projects.services;

import java.util.List;

import com.opd.projects.model.Presciption;

public interface PresciptionService {
	Presciption insert(Presciption p);
	Presciption Search(Integer pid);
	void delete(Integer pid);
	Presciption update(Presciption p);
	List<Presciption> getAll();
}
