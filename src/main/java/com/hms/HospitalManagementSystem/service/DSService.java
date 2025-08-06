package com.hms.HospitalManagementSystem.service;

import java.sql.Date;
//import java.util.List;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.HospitalManagementSystem.dao.DSDAO;
import com.hms.HospitalManagementSystem.model.DoctorAvailability;

import lombok.extern.slf4j.Slf4j;


@Service
@Slf4j
public class DSService {
	
	@Autowired
	DSDAO dao;

	public String addAv(DoctorAvailability obj) {
		
		log.info("Creating the Availability of Doctor");
		log.info("In the service class "+obj);
		return dao.addAv(obj);
	}

	public DoctorAvailability viewAv(int doctorId,Date tdate) {
		
		log.info("Fetching the Availability of Doctor with Doctor ID: "+doctorId);
		return dao.viewAv(doctorId,tdate);
	}

	public String updateAv(DoctorAvailability obj,int id ) {
		
		Optional<DoctorAvailability> existingAvailability = dao.viewAvailabilityById(id);
		if(existingAvailability!=null)
		{
			existingAvailability.get().setDate(obj.getDate());
			existingAvailability.get().setDoctorid(obj.getDoctorid());
			existingAvailability.get().setTimeslot(obj.getTimeslot());
		}
		log.info("Updae the Doctor Availability");
		return dao.updateAv(existingAvailability.get());
	}
	
	public List<DoctorAvailability> getNext7DaysAvailability(int doctorId) {
		
		log.info("Fetching the Doctor Availibility for next 7 days with Doctor ID: "+doctorId);
		return dao.getNext7DaysAvailability(doctorId);
	}
	
}
