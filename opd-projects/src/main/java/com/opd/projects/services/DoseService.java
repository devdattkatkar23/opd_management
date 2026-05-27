package com.opd.projects.services;

import java.util.List;


import com.opd.projects.model.Dose;

public interface DoseService {
	Dose insert(Dose p);
    Dose Search(Integer did);
	void delete(Integer did);
	Dose update(Dose p);
	List<Dose> getAll();
}
