package com.opd.projects.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.opd.projects.model.Medicine;

@Repository
@Qualifier("medRepo")
public interface MedicineRepository extends JpaRepository<Medicine,Integer>{

}
