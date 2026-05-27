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
import com.opd.projects.model.Presciption;
import com.opd.projects.services.PresciptionService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:4200")
public class PresciptionController {
	 @Autowired
	 private PresciptionService ps;
	 @GetMapping("/prescription")
	 	public List<Presciption> getAll()
	 	{
	 	return ps.getAll();
	 	}
	 @PostMapping("/prescription")
	 public ResponseEntity<Presciption> insert(@Validated @RequestBody Presciption p)
	 {
	  Presciption result=ps.insert(p);
	  return new ResponseEntity<>(result,HttpStatus.CREATED);
	 }
    @GetMapping("/prescription/{pid}")
   public ResponseEntity<Presciption> search(@PathVariable("pid") Integer pid)
   {
   Presciption p=ps.Search(pid);
   return new ResponseEntity<>(p,HttpStatus.OK);
   }
    @DeleteMapping("/prescription/{pid}")
    public ResponseEntity<Void> delete(@PathVariable("pid") Integer pid)
    {
    	ps.delete(pid);
    	return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @PutMapping("/prescription/{pid}")
    public ResponseEntity<Presciption> search(@PathVariable("pid") Integer pid, @Validated @RequestBody Presciption p)
    {
    	p.setPresciptionid(pid);
    	Presciption results=ps.update(p);
    	return new ResponseEntity<>(results,HttpStatus.OK);
    }
}
