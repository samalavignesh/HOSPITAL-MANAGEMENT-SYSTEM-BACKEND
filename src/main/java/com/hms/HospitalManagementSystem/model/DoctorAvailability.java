package com.hms.HospitalManagementSystem.model;

import java.sql.Date;

//import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Table(name="Availability")
@Data
public class DoctorAvailability {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	 int id;
	
	 int doctorid;
	
	 Date date;
	
	 String timeslot;

	
}
