package com.hms.HospitalManagementSystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name="Doctor")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorManagement {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	int doctorid;
	String doctorname;
	String mail;
	String password;
	String phoneno;
	String domain;
	int experience;
	String degree;
	String address;


}
