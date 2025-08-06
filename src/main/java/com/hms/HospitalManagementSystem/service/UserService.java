package com.hms.HospitalManagementSystem.service;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.HospitalManagementSystem.dao.UserDAO;
import com.hms.HospitalManagementSystem.model.User;
import com.hms.HospitalManagementSystem.model.UserLogin;

import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Optional;
 
@Slf4j
@Service
public class UserService {

 
    @Autowired
    private UserDAO userDAO;
 
    public User registerUser(User user) {
    	log.info("In the user registration "+user);
        log.info("Registering user with email: {}", user.getEmail());
        String email = user.getEmail();
        if(userDAO.existsByEmail(email))
        { return null;
        }
        return userDAO.registerUser(user);
    }

 
    public boolean existsById(Integer id) {
        return userDAO.existsById(id);
    }
 
    public Optional<User> getUserByEmail(String email) {
        log.info("Fetching user by email: {}", email);
        return userDAO.getUserByEmail(email);
    }
 
    public Optional<User> getUserById(Integer id) {
        log.info("Fetching user by ID: {}", id);
        return userDAO.getUserById(id);
    }
 
    public List<User> getAllUsers(){
        log.info("Fetching all users");
        return userDAO.getAllUsers();
    }
 
 
    public String deleteUserById(int id) {
        log.warn("Deleting user with ID: {}", id);
        Optional<User> user = userDAO.getUserById(id);
        if (user.isPresent()) {
            userDAO.deleteUserById(id);
            return "Delteled Succesfully";
        } else {
            return "Not found ";
        }
    }

    public String updateUserByEmail(String email,User user) {
    	if(userDAO.updateUserByEmail(email, user)!=null)
    	{
    		return "Updated Succesfully";
    	}
    	else {
    		return "Not updated there is an error";
    	}
    }
 
    public boolean checkPassword(String enteredpassword, String correctpassword) {
        return enteredpassword.equals(correctpassword);
    }

	public boolean existsByEmail(String email) {
 
		return userDAO.existsByEmail(email);
	}

 
	public int LoginUser(UserLogin userLogin) {
        Optional<User> user = userDAO.getUserByEmail(userLogin.getEmail());
        if(user.isEmpty())
        {
        	return 0;
        }
        String password = userLogin.getPassword();
        log.info("In the login method ");
        String existPassword = user.get().getPassword();
 
        if(existPassword.isEmpty())
        {
        	return -1;
        }
        if (user.isPresent() && checkPassword(password,existPassword)){
        	log.info("In the existed record...");
            return user.get().getUserID();
        }
        else {
        	 return -1; 
        }
	}
 
 
}