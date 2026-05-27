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
import com.opd.projects.model.Dose;
import com.opd.projects.services.DoseService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:4200")
public class DoseController {
	 @Autowired
	 private DoseService ds;
	 @GetMapping("/dose")
 	public List<Dose> getAll()
 	{
 	return ds.getAll();
 	}
	 @PostMapping("/dose")
	 public ResponseEntity<Dose> insert(@Validated @RequestBody Dose p)
	 {
	  Dose result=ds.insert(p);
	  return new ResponseEntity<>(result,HttpStatus.CREATED);
	 }
	 @GetMapping("/dose/{did}")
	    public ResponseEntity<Dose> search(@PathVariable("did") Integer did)
	    {
	    Dose p=ds.Search(did);
	    return new ResponseEntity<>(p,HttpStatus.OK);
	    }
	 @DeleteMapping("/dose/{did}")
	    public ResponseEntity<Void> delete(@PathVariable("did") Integer did)
	    {
	    	ds.delete(did);
	    	return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }
	 @PutMapping("/dose/{did}")
	    public ResponseEntity<Dose> search(@PathVariable("did") Integer did, @Validated @RequestBody Dose p)
	    {
	    	p.setDoseid(did);
	    	Dose results=ds.update(p);
	    	return new ResponseEntity<>(results,HttpStatus.OK);
	    }
}
