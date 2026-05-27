package com.opd.projects.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.opd.projects.dto.UserDto;
import com.opd.projects.exception.ResourceNotFoundException;
import com.opd.projects.model.User;
import com.opd.projects.repository.UserRepository;


@Service
public class UserServiceImpl implements UserService,UserDetailsService{
    @Autowired
    @Qualifier("useRepo")
    private UserRepository useRepo;
    @Autowired
    PasswordEncoder passwordEncoder;
	@Override
	public User insert(UserDto p) {
		Optional<User> opt=useRepo.findByEmailid(p.getEmailid());
		if(opt.isPresent())
		{
			throw new RuntimeException("user already existes");
		}
		else
		{
		User un=new User();
		un.setEmailid(p.getEmailid());
		un.setPassword(passwordEncoder.encode(p.getPassword()));
		un.setRole(p.getRole());
		un.setUsername(p.getUsername());
		return useRepo.save(un);
		}
		
	}

	@Override
	public User Search(Integer pid) {
		User p=useRepo.findById(pid).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+pid));
		return p;
	}

	@Override
	public void delete(Integer pid) {
		User p=useRepo.findById(pid).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+pid));
		useRepo.deleteById(pid);
	}

	@Override
	public User update(User p) {
		User oldu=useRepo.findById(p.getUserid()).orElseThrow(()->new ResourceNotFoundException("Patient not found with id"+p.getUserid()));
		oldu.setRole(p.getRole());
		oldu.setEmailid(p.getEmailid());
		oldu.setPassword(p.getPassword());
		oldu.setUsername(p.getUsername());
		return useRepo.save(oldu);
	}

	@Override
	public List<User> getAll() {
		// TODO Auto-generated method stub
		return useRepo.findAll();
	}

	@Override
	public User login(String emailid, String password) {
		// TODO Auto-generated method stub
		return useRepo.findByEmailidAndPassword(emailid, password);
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user=useRepo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found") );
		return org.springframework.security.core.userdetails.User
				.withUsername(user.getUsername())
				.password(user.getPassword())
				.roles(user.getRole())
				.build();
	}

	@Override
	public User searchByUsername(String uname) {
		User user=useRepo.findByUsername(uname)
				.orElseThrow(() -> new UsernameNotFoundException("User not found") );
		return user;
	}

}
