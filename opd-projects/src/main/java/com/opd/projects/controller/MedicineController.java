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
import com.opd.projects.model.Medicine;
import com.opd.projects.services.MedicineService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:4200")
public class MedicineController {
  @Autowired
  private MedicineService ms;
  @GetMapping("/medicine")
	public List<Medicine> getAll()
	{
	return ms.getAll();
	}
  @PostMapping("/medicine")
  public ResponseEntity<Medicine> insert(@Validated @RequestBody Medicine p)
  {
  	Medicine result=ms.insert(p);
  	return new ResponseEntity<>(result,HttpStatus.CREATED);
  }
  @GetMapping("/medicine/{mid}")
  public ResponseEntity<Medicine> search(@PathVariable("mid") Integer mid)
  {
  	Medicine p=ms.Search(mid);
  	return new ResponseEntity<>(p,HttpStatus.OK);
  }
  @DeleteMapping("/medicine/{mid}")
  public ResponseEntity<Void> delete(@PathVariable("mid") Integer mid)
  {
  	ms.delete(mid);
  	return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }
   @PutMapping("/medicine/{mid}")
   public ResponseEntity<Medicine> search(@PathVariable("mid") Integer mid, @Validated @RequestBody Medicine p)
  {
	p.setMedicineid(mid);
	Medicine results=ms.update(p);
	return new ResponseEntity<>(results,HttpStatus.OK);
   }
}
