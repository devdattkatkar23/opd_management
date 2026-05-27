package com.opd.projects.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.opd.projects.model.Patient;

@Repository
@Qualifier("patRepo")
public interface PatientRepository extends JpaRepository<Patient,Integer>{
Patient findByName(String name);
}
