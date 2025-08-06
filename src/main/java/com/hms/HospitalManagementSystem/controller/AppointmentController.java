package com.hms.HospitalManagementSystem.controller;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hms.HospitalManagementSystem.model.Appointment;
import com.hms.HospitalManagementSystem.model.DoctorAvailability;
import com.hms.HospitalManagementSystem.model.DoctorManagement;
import com.hms.HospitalManagementSystem.service.AppointmentService;



@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/appointment")
public class AppointmentController {
	

	
	@Autowired
	 AppointmentService service;
	
	

	@PostMapping("/addappointment")
	public ResponseEntity<String> addAppointment(@RequestBody Appointment obj)
	{
		String str=service.addAppointment(obj);
		return new ResponseEntity<>(str,HttpStatus.CREATED);
	}
	
	@GetMapping("/viewAppointmentbyDoctor/{doctorId}")
	public List<Appointment> viewAppointnentbyDoctor(@PathVariable int doctorId)
	{
		return service.viewAppointnentbyDoctor(doctorId);
	}
	
	@GetMapping("/viewApointmentbyId/{apid}")
	public Optional<Appointment> viewApointmentById(@PathVariable int apid)
	{
		
		return service.viewAppointmentById(apid);
	}
	
	@GetMapping("/viewUpcomingAppointmentbyDoctor/{doctorId}")
	public List<Appointment> viewUpcomingAppointmentbyDoctor(@PathVariable int doctorId)
	{
		return service.viewUpcomingAppointmentbyDoctor(doctorId);
	}
	
	@GetMapping("/viewAppointmentsByPatient/{patientId}")
	public List<Appointment> viewAppointmentsByPatient(@PathVariable int patientId)
	{
		return service.viewAppointmentsByPatient(patientId);
	}
	

	
	@PutMapping("/updateAppointmentByObj/{id}")
	public ResponseEntity<String> updateAppointmentByObj(@PathVariable int id ,@RequestBody Appointment obj)
	{

		String str=service.updateAppointmentByObj(obj,id);
		return new ResponseEntity<>(str,HttpStatus.OK);
	}
	
	
	@PutMapping("/completeAppointment/{id}")
	public ResponseEntity<String> completedAppointment(@PathVariable int id)
	{
		String str=service.completedAppointment(id);
		return new ResponseEntity<>(str,HttpStatus.OK);
	}
	
	
	@PutMapping("/cancelAppointment/{id}")
	public ResponseEntity<String> cancelAppointment(@PathVariable int id )
	{
		String str=service.cancelAppointment(id);
		return new ResponseEntity<>(str,HttpStatus.OK);
	}
	
	@DeleteMapping("/deletAppointment/{id}")
	public ResponseEntity<String> deleteAppointment(@PathVariable int id)
	{
		String str=service.deleteAppointment(id);
		return new ResponseEntity<>(str,HttpStatus.OK);
	}

	
	
	//doctors route 
	@GetMapping("/getdomains")
	public List<String> getDomains()
	{
		return service.getDomains();
	}
	
	
	//doctors route
	@GetMapping("/getdoctorsbydomain/{domain}") 
	public List<DoctorManagement> getDoctorsByDomain(@PathVariable String domain)
	{
		return service.findByDomain(domain);
	}

	
	
	//availability route
	@GetMapping("/viewDoctorsAvailability/{docid}")
	public DoctorAvailability viewDoctorsAvailability(@PathVariable int docid,@RequestParam Date tdate)
	{
		return service.viewDoctorsAvailability(docid,tdate);
	}
	//completed above all layered architecture...
	
}
