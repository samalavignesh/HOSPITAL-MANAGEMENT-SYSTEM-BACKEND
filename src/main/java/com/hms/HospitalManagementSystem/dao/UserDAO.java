package com.hms.HospitalManagementSystem.dao;
 
import java.util.List;
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hms.HospitalManagementSystem.model.User;
import com.hms.HospitalManagementSystem.repository.UserRepository;
import com.hms.HospitalManagementSystem.service.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
 
@Component
public class UserDAO {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
 
	
	@Autowired
	UserRepository userRepo;
	 public User registerUser(User user) {
	    	System.out.println("In the user registration "+user);
	        logger.info("Registering user with email: {}", user.getEmail());
	        return userRepo.save(user);
	    }
 
	    public boolean existsById(Integer id) {
	        return userRepo.existsById(id);
	    }
 
	    public Optional<User> getUserByEmail(String email) {
	        logger.info("Fetching user by email: {}", email);
	        return userRepo.findByEmail(email);
	    }
 
	    public Optional<User> getUserById(Integer id) {
	        logger.info("Fetching user by ID: {}", id);
	        return userRepo.findById(id);
	    }
 
	    public List<User> getAllUsers(){
	        logger.info("Fetching all users");
	        return userRepo.findAll();
	    }
 
 
	    public void deleteUserById(int id) {
	        logger.warn("Deleting user with ID: {}", id);
	        userRepo.deleteById(id);
	    }

	    public User updateUserByEmail(String email,User user) {
	        User user1 = userRepo.findByEmail(email)
	                .orElseThrow(() -> {
	                    logger.error("User not found with ID: {}", email);
	                    return new RuntimeException("User not present with " + email);
	                });
	        user1.setUserID(user1.getUserID());
	        user1.setEmail(user1.getEmail());
	        user1.setName(user.getName());
	        user1.setPhone(user.getPhone());
	        user1.setAddress(user.getAddress());
	        user1.setPassword(user.getPassword());
	        user1.setAge(user.getAge());
	        user1.setBloodgroup(user.getBloodgroup());
	        user1.setGender(user.getGender());
	        
	        return userRepo.save(user1);
	    }
 
		public boolean existsByEmail(String email) {
			return userRepo.existsByEmail(email);
		}
 
}