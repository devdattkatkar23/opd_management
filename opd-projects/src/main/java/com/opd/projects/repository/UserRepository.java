package com.opd.projects.repository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.opd.projects.model.User;

@Repository
@Qualifier("useRepo")
public interface UserRepository extends JpaRepository<User,Integer> {
	Optional<User> findByEmailid(String emailid);
	Optional<User> findByUsername(String username);
	User findByEmailidAndPassword(String emailid,String password);
}
