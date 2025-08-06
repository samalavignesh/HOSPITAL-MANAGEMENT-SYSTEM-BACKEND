package com.hms.HospitalManagementSystem.model;

import org.springframework.stereotype.Component;

import lombok.Data;




@Data
@Component
public class UserLogin {
   
	 String email;
     String password;
    
    
}
