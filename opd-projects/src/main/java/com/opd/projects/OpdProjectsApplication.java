package com.opd.projects;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.opd.projects.model.User;
import com.opd.projects.repository.UserRepository;

@SpringBootApplication
public class OpdProjectsApplication {

	public static void main(String[] args) {
		SpringApplication.run(OpdProjectsApplication.class, args);
	}
	 @Bean
	    CommandLineRunner createAdmin(UserRepository repo, PasswordEncoder encoder) {
    	return args -> {
    		System.out.println("Creating admin check...");
    		
    		if(repo.findByUsername("admin").orElse(null) == null) {
    			System.out.println("Admin not found,creating admin user");
    			User admin= new User();
    			admin.setUsername("admin");
    			admin.setEmailid("admin@email.com");
    			admin.setPassword(encoder.encode("admin123"));
    			admin.setRole("ADMIN");
    			
    			repo.save(admin);
    			System.out.println("Admin created");
    		}
    		else {
    			System.out.println("Admin alredy exists");
    		}
    	};
    }
}
