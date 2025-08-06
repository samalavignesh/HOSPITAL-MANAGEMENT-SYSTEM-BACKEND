package com.hms.HospitalManagementSystem.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "User")
@Data

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int userID;

    String name;

    String role;

    String email;

    String phone;

    String password;
    
    String address;
    
    String gender;
    
    int age;
    
    String bloodgroup;
    
   
}
