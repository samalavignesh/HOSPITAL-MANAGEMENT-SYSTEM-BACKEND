package com.hms.HospitalManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hms.HospitalManagementSystem.model.DoctorManagement;
import com.hms.HospitalManagementSystem.repository.DoctorManagementRepository;


@Component
public class DoctorManagementDAO {

	@Autowired
	DoctorManagementRepository docRepo;
	
	public List<DoctorManagement> getAllDoctors() {
		
		return docRepo.findAll();
	}

	public String insertdoctor(DoctorManagement docObj) {
		docRepo.save(docObj);
		return "Inserted Successfully into the DB";
	}

	public String deletedoctor(int docid) {

		docRepo.deleteById(docid);
		return "Deleted successfully from DB";
	}
	

	public DoctorManagement fetchDoctorbyEmail(String email) {

		return docRepo.findByMail(email);
	}

	public String updateDoctorProfile(DoctorManagement docObj) {

		docRepo.save(docObj);
		return "Doctor Profile Updated Sucesfully";
	 
	}

	public Optional<DoctorManagement> getDoctorById(int id) {

		return docRepo.findById(id);
	}
}
