package com.hms.HospitalManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.HospitalManagementSystem.dao.DoctorManagementDAO;
import com.hms.HospitalManagementSystem.model.DoctorLogin;
import com.hms.HospitalManagementSystem.model.DoctorManagement;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DoctorManagementService {
	
	@Autowired
	DoctorManagementDAO docDAO;

	public List<DoctorManagement> getAllDoctors() {
		
		log.info("Fetching all the Doctors");
		return docDAO.getAllDoctors();
	}

	public String insertdoctor(DoctorManagement docObj) {
		
		log.info("Creating the Doctor Profile");
		return docDAO.insertdoctor(docObj);
	}

	public String deletedoctor(int docid) {
		
		log.info("Deleting the Doctor Profile by Doctor ID: "+docid);
		return docDAO.deletedoctor(docid);
	}

	public int doctorLogin(DoctorLogin loginObj){
		String email=loginObj.getEmail();
		String password=loginObj.getPassword();
		DoctorManagement existedRecord= docDAO.fetchDoctorbyEmail(email);
		
		if(existedRecord==null)
		{
			return 0;
		}
		if(existedRecord.getPassword().equals(password))
		{
			log.info("Login Successfully Done");
			return existedRecord.getDoctorid();
		}
		else {
			log.error("Invalid Credentials");
			return -1;
		}
	}

	public String updateDoctorProfile(int id ,DoctorManagement docObj) {
		
		Optional<DoctorManagement> existingDoctor = docDAO.getDoctorById(id);
		if(existingDoctor!=null)
		{
			existingDoctor.get().setAddress(docObj.getAddress());
			existingDoctor.get().setDegree(docObj.getDegree());
			existingDoctor.get().setDoctorname(docObj.getDoctorname());
			existingDoctor.get().setDomain(docObj.getDomain());
			existingDoctor.get().setExperience(docObj.getExperience());
			existingDoctor.get().setMail(docObj.getMail());
//			existingDoctor.get().setDoctorid(id);
			existingDoctor.get().setPassword(docObj.getPassword());
			existingDoctor.get().setPhoneno(docObj.getPassword());
		}
		log.info("Updating the Doctor Profile");
		return docDAO.updateDoctorProfile(existingDoctor.get());
	}

	
	public Optional<DoctorManagement> getDoctorById(int id) {
		
		log.info("Fetching Doctor By ID: "+id);
		return docDAO.getDoctorById(id);
	}

}
