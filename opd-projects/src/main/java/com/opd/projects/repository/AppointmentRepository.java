package com.opd.projects.repository;

import org.springframework.beans.factory.annotation.Qualifier;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.opd.projects.model.Appointment;

@Repository
@Qualifier("appRepo")
public interface AppointmentRepository extends JpaRepository<Appointment,Integer>{

}
