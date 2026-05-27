package com.opd.projects.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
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

import com.opd.projects.dto.LoginDto;
import com.opd.projects.dto.UserDto;
import com.opd.projects.model.User;
import com.opd.projects.services.UserService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:4200")
public class UserController {
	@Autowired
    private UserService us;
	@Autowired
	AuthenticationManager authenticationManager;
	 @GetMapping("/user")
 	public List<User> getAll()
 	{
 	return us.getAll();
 	}
	 @PostMapping("/user")
	    public ResponseEntity<User> insert(@Validated @RequestBody UserDto p)
	    {
	    	User result=us.insert(p);
	    	return new ResponseEntity<>(result,HttpStatus.CREATED);
	    }
	 @PostMapping("/login")
	    public ResponseEntity<User> login(@Validated @RequestBody LoginDto p)
	    {
		Authentication au= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
						  p.getUsername(),
						  p.getPassword()
						  
						  ));
		User user=us.searchByUsername(au.getName());
	    return new ResponseEntity<>(user,HttpStatus.OK);
	       
	    }
	 @GetMapping("/user/{pid}")
	    public ResponseEntity<User> search(@PathVariable("pid") Integer pid)
	    {
	    	User p=us.Search(pid);
	    	return new ResponseEntity<>(p,HttpStatus.OK);
	    }
	 @DeleteMapping("/user/{pid}")
	    public ResponseEntity<Void> delete(@PathVariable("pid") Integer pid)
	    {
	    	us.delete(pid);
	    	return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }
	 @PutMapping("/user/{pid}")
	    public ResponseEntity<User> search(@PathVariable("pid") Integer pid, @Validated @RequestBody User p)
	    {
	    	p.setUserid(pid);
	    	User results=us.update(p);
	    	return new ResponseEntity<>(results,HttpStatus.OK);
	    }
	  @PostMapping("/logout")
	  public  ResponseEntity<Map<String,String>> logout(HttpServletRequest request,HttpServletResponse response) {
		  request.getSession().invalidate();
		  Cookie cookie= new Cookie("JESSIONID",null);
		  cookie.setMaxAge(0);
		  cookie.setPath("/");
		  
		  response.addCookie(cookie);
		  Map<String,String> map=new HashMap<>();
		  map.put("message", "Logged out");
				  
		  
		  return new ResponseEntity<>(map,HttpStatus.OK);
	  }
}
