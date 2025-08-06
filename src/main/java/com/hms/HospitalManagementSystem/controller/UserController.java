package com.hms.HospitalManagementSystem.controller;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.hms.HospitalManagementSystem.model.User;
import com.hms.HospitalManagementSystem.model.UserLogin;
import com.hms.HospitalManagementSystem.service.UserService;

import java.util.List;
import java.util.Optional;
 
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/users")
public class UserController {
 
    @Autowired
    private UserService userService;
    
    @GetMapping("/all")
    public List<User> allUsers (){
        return userService.getAllUsers();
    }
 
    @GetMapping("/{id}")
    public ResponseEntity<String> userExistsById(@PathVariable Integer id) {
        if(userService.existsById(id)) {
        	return new ResponseEntity<>("User Exist", HttpStatus.OK);
        }
        return new ResponseEntity<>("User  not Exist", HttpStatus.OK);
    }
 
    
    
    @GetMapping("/data/{id}")
    public Optional<User> getUserData(@PathVariable Integer id)
    {
        return userService.getUserById(id);
    }
    
    @GetMapping("/dataByEmail/{email}")
    public Optional<User> getUserDataByEmail(@PathVariable String email)
    {
    	System.out.println("Here the data is "+email);
    	return userService.getUserByEmail(email);
    }


    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        User registeredUser = userService.registerUser(user);
        if(registeredUser != null)
        {
        	return new ResponseEntity<>("registration successful", HttpStatus.CREATED);
        }
        else {
        	return new ResponseEntity<>("Registration Unsuccessful", HttpStatus.OK);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<Integer> loginUser(@RequestBody UserLogin userLogin) {
    	System.out.println("In the login method "+userLogin);
        int stReturn = userService.LoginUser(userLogin);
        
        if(stReturn==0)
        {
        	
        	return new ResponseEntity<>(0, HttpStatus.OK);
        }
        else if(stReturn==-1)
        {
        	return new ResponseEntity<>(-1, HttpStatus.OK);
        }
        return new ResponseEntity<>(stReturn, HttpStatus.OK);
         
    }

    @PutMapping("/updateByEmail/{email}")
    public ResponseEntity<String> updateUser(@PathVariable String email,@RequestBody User user) {
    	
        String stReturn = userService.updateUserByEmail(email, user);
        return new ResponseEntity<>(stReturn, HttpStatus.OK);
    } 
    
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
    	 String stReturn = userService.deleteUserById(id);
    	 return new ResponseEntity<>(stReturn, HttpStatus.OK);
    }
}