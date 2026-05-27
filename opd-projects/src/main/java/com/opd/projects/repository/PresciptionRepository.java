package com.opd.projects.repository;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.opd.projects.model.Presciption;

@Repository
@Qualifier("preRepo")
public interface PresciptionRepository extends JpaRepository<Presciption,Integer>{

}
