package com.opd.projects.services;

import java.util.List;

import com.opd.projects.dto.UserDto;
import com.opd.projects.model.User;


public interface UserService {
	User insert(UserDto p);
	User Search(Integer pid);
	void delete(Integer pid);
	User update(User p);
	List<User> getAll();
	User login(String emailid,String password);
	User searchByUsername(String uname);
}
