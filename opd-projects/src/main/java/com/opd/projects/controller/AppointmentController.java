package com.opd.projects.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.opd.projects.model.Appointment;
import com.opd.projects.services.AppointmentService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:4200")
public class AppointmentController {
   @Autowired
   private AppointmentService as;
   @GetMapping("/appointment")
  	public List<Appointment> getAll()
  	{
  	return as.getAll();
  	}
   @PostMapping("/appointment")
   public ResponseEntity<Appointment> insert(@Validated @RequestBody Appointment p)
   {
   	Appointment result=as.insert(p);
   	return new ResponseEntity<>(result,HttpStatus.CREATED);
   }
   @GetMapping("/appointment/{aid}")
   public ResponseEntity<Appointment> search(@PathVariable("aid") Integer aid)
   {
   	Appointment p=as.Search(aid);
   	return new ResponseEntity<>(p,HttpStatus.OK);
   }
   @DeleteMapping("/appointment/{aid}")
   public ResponseEntity<Void> delete(@PathVariable("aid") Integer aid)
   {
   	as.delete(aid);
   	return new ResponseEntity<>(HttpStatus.NO_CONTENT);
   }
   @PutMapping("/appointment/{aid}")
   public ResponseEntity<Appointment> search(@PathVariable("aid") Integer aid, @Validated @RequestBody Appointment p)
  {
	p.setAppointmentid(aid);
	Appointment results=as.update(p);
	return new ResponseEntity<>(results,HttpStatus.OK);
   }
}
