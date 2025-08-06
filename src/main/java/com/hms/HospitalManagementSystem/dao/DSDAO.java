package com.hms.HospitalManagementSystem.dao;

import java.sql.Date;
//import java.util.List;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hms.HospitalManagementSystem.model.DoctorAvailability;
import com.hms.HospitalManagementSystem.repository.DSRepository;



@Repository
public class DSDAO {
	
	@Autowired
	DSRepository dsRepo;
	
	public String addAv(DoctorAvailability obj) {
		dsRepo.save(obj);
		return "Availability Added Successfully";
	}
	
	public DoctorAvailability viewAv(int doctorId,Date tdate) {	
		return dsRepo.findByDoctor(doctorId,tdate);
	}
	
	public String updateAv(DoctorAvailability obj) {

		dsRepo.save(obj);
		return "Updated succesfully";
	}
	
	public List<DoctorAvailability> getNext7DaysAvailability(int doctorId) {
		return dsRepo.findAvailabilityNext7Days(doctorId);
	}

	public Optional<DoctorAvailability> viewAvailabilityById(int id) {
		return dsRepo.findById(id);
	}

	

}
