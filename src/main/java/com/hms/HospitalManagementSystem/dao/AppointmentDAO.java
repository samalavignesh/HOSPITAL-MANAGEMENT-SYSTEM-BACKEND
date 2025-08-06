package com.hms.HospitalManagementSystem.dao;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hms.HospitalManagementSystem.model.Appointment;
import com.hms.HospitalManagementSystem.model.DoctorAvailability;
import com.hms.HospitalManagementSystem.model.DoctorManagement;
import com.hms.HospitalManagementSystem.repository.AppointmentRepository;
import com.hms.HospitalManagementSystem.repository.DSRepository;
import com.hms.HospitalManagementSystem.repository.DoctorManagementRepository;


@Component
public class AppointmentDAO {
	
	@Autowired
	AppointmentRepository repo; 
	
	@Autowired
	DoctorManagementRepository doctorRepo;
	
	@Autowired
	DSRepository availRepo;
	

	public String addAppointment(Appointment obj) {
		repo.save(obj);
		return "Appointment Created Succesfully";
	}

    public Optional<Appointment> viewAppointmentById(int apid) {

    	return repo.findById(apid);
	}
	
	public List<Appointment> viewAppointnentbyDoctor(int doctorId) {
		System.out.println("In the dao with the data of doctor id as "+doctorId);
		return repo.findByDoctoridOrderByAppointmentdateDesc(doctorId);
	}

	
    public String updateAppointment(int id, Date newdate,int newtimeslot,int doctorid) {
    int rows = repo.updateAppointment(id, newdate,newtimeslot);
    return rows > 0 ? "Appointment Updated Successfully" : "Appointment Not Found";
    
    
    }
    
    

	public List<Appointment> getAll() {
		return repo.findAll();
	}

	public String completedAppointment(int id) {
		
		int rows = repo.completedAppointment(id);
		return rows > 0 ? "Appointment status Updated to Completed" : "Appointment Not Found";
		
	}

	public String  cancelAppointment(int id) {
		
		int rows =repo.cancelAppointment(id);	
		return rows > 0 ? "Appointment status Updated to Cancelled" : "Appointment Not Found";
	}

	
	//Doctors urls
	public List<String> getDomains() {
		
		return doctorRepo.getDomains();
	}


	public List<DoctorManagement> findByDomain(String domain) {
		return doctorRepo.findByDomain(domain);
	}


	//availability urls 
	public DoctorAvailability viewAvailabilitybyDoctor(int docid, Date tad) {
		return availRepo.viewAvailabilitybyDoctor(docid, tad);
	}


	public int updateAvailability(String upting, int docid, Date tad) {
		
		return availRepo.updateAvailability(upting,docid,tad);
		
	}


	public int updatAvailabilityById(int availId, Date newdate, String upting) {
		
		System.out.println("In the DAO class "+availId+" "+newdate+" "+upting);
		
		System.out.println("The data to update is "+availId+" " +newdate+" "+upting);
		
		return availRepo.updatAvailabilityById(availId,newdate,upting);
		
	}

	public String deleteAppointment(int id) {

		 repo.deleteById(id);
		 return "Deleted Succesfully";
	}

	public String updateAppointmentByObj(Appointment obj) {
		 repo.save(obj);
		 return "Updated Succesfully";
	}

	public List<Appointment> viewUpcomingAppointmentbyDoctor(int doctorId) {
		
		return repo.viewUpcomingAppointmentbyDoctor(doctorId);
	}
	
	public List<Appointment> viewAppointmentsByPatient(int patientId) {
			
			return repo.viewAppointmentsByPatient(patientId);
		}



	

	
}
