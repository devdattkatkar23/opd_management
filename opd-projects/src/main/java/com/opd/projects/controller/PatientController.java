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

import com.opd.projects.model.Patient;
import com.opd.projects.services.PatientService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:4200")
public class PatientController {
    @Autowired
    private PatientService ps;
    @GetMapping("/patients")
    	public List<Patient> getAll()
    	{
    	return ps.getAll();
    	}
    @PostMapping("/patients")
    public ResponseEntity<Patient> insert(@Validated @RequestBody Patient p)
    {
    	Patient result=ps.insert(p);
    	return new ResponseEntity<>(result,HttpStatus.CREATED);
    }
    @GetMapping("/patientsnm/{name}")
    public ResponseEntity<Patient> search(@PathVariable("name") String name)
    {
    	Patient p=ps.searchnm(name);
    	return new ResponseEntity<>(p,HttpStatus.OK);
    }
    @DeleteMapping("/patients/{pid}")
    public ResponseEntity<Void> delete(@PathVariable("pid") Integer pid)
    {
    	ps.delete(pid);
    	return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PutMapping("/patients/{pid}")
    public ResponseEntity<Patient> search(@PathVariable("pid") Integer pid, @Validated @RequestBody Patient p)
    {
    	p.setPatientid(pid);
    	Patient results=ps.update(p);
    	return new ResponseEntity<>(results,HttpStatus.OK);
    }
    @GetMapping("/patients/{pid}")
    public ResponseEntity<Patient> getById(@PathVariable("pid") Integer pid) {
        Patient p = ps.getById(pid);
        return new ResponseEntity<>(p, HttpStatus.OK);
    }
}
