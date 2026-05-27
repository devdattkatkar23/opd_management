package com.opd.projects.services;

import java.util.List;


import com.opd.projects.model.Patient;

public interface PatientService {
Patient insert(Patient p);
Patient Search(Integer pid);
void delete(Integer pid);
Patient update(Patient p);
List<Patient> getAll();
Patient searchnm(String name);
Patient getById(Integer pid);
}
