package com.hms.HospitalManagementSystem.controller;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hms.HospitalManagementSystem.model.DoctorAvailability;
import com.hms.HospitalManagementSystem.service.DSService;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/availability")
public class DSController {

	@Autowired
	DSService service;
	
	

	@PostMapping("/addAvailability")
	public ResponseEntity<String> addAvailability(@RequestBody DoctorAvailability obj) {
		
		System.out.println("The data entered in the controled body us "+obj);
		String str=service.addAv(obj);
		return new ResponseEntity<>(str,HttpStatus.CREATED);
	}
	
	@GetMapping("/viewAvailability")
	public DoctorAvailability viewAvailability(@RequestParam int doctorId,@RequestParam Date tdate){
		return service.viewAv(doctorId,tdate);
	}
	
	@GetMapping("/viewnext7days/{doctorId}")
	public List<DoctorAvailability> getNext7DaysAvailability(@PathVariable int doctorId) {
		return service.getNext7DaysAvailability(doctorId);
	}
	
	@PutMapping("/updateAvailability/{id}")
	public ResponseEntity<String> updateAvailability(@PathVariable int id,@RequestBody DoctorAvailability obj) {
		
		String str=service.updateAv(obj,id);
		return new ResponseEntity<>(str,HttpStatus.OK);
	}
	
	


}
