package com.hms.HospitalManagementSystem.service;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hms.HospitalManagementSystem.dao.AppointmentDAO;
import com.hms.HospitalManagementSystem.model.Appointment;
import com.hms.HospitalManagementSystem.model.DoctorAvailability;
import com.hms.HospitalManagementSystem.model.DoctorManagement;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class  AppointmentService {

	@Autowired
	AppointmentDAO appointmentDao;


	public String addAppointment(Appointment obj) {

		int docid=obj.getDoctorid();
		Date tad=obj.getAppointmentdate();


		int tslot=obj.getTimeslot();
		int indexToBook = tslot-9;
		if(tslot>13)
		{
			indexToBook--;
		}
		

		DoctorAvailability dummy = appointmentDao.viewAvailabilitybyDoctor(docid,tad);
		if(dummy==null)
		{
			log.error("Doctor is not available or Available status is not updated on "+tad);
			return "The doctor is not available or the available status is not updated for that time period";
		}
		
		
		String rsslot = dummy.getTimeslot();

		log.info("In the add appointment "+dummy);
		log.info("The required time slot is "+rsslot);

		String upting = parseTimeSlot(indexToBook,rsslot);
		
		log.info("The resulted string is "+upting);

		appointmentDao.updateAvailability(upting,docid,tad);

		return appointmentDao.addAppointment(obj);
	}

	public List<Appointment> viewAppointnentbyDoctor(int doctorId) {
		
		log.info("Fetching the Appointment by Doctor with Doctor ID: "+doctorId);
		return appointmentDao.viewAppointnentbyDoctor(doctorId);
	}
	
	
	public List<Appointment> getAll() {
		
		log.info("Fetching all the Appointments");
		return appointmentDao.getAll();
	}

	
	public String completedAppointment(int id) {
		
		log.info("Completed Appointment with Id: "+id);
		return appointmentDao.completedAppointment(id);

	}

	public String cancelAppointment(int id) {
		
		log.info("Canceled Appointment with Id: "+id);
		return appointmentDao.cancelAppointment(id);
	}

	
	public List<String> getDomains() {
		
		log.info("Fetching all the Domains of Doctors");
		return appointmentDao.getDomains();
	} 

	public List<DoctorManagement> findByDomain(String domain) {
		
		log.info("Fetching all the Doctors with Domain "+domain);
		return appointmentDao.findByDomain(domain);
	}

	
	public DoctorAvailability viewDoctorsAvailability(int docid, Date tdate) {
		
		log.info("Fetch the Doctor Availability on "+tdate);
		return appointmentDao.viewAvailabilitybyDoctor(docid,tdate);
	}

	public Optional<Appointment> viewAppointmentById(int apid) {
		
		log.info("Fetch the Appointment by the Appointment Id: "+apid);
		return appointmentDao.viewAppointmentById(apid);
	}

	public String deleteAppointment(int id) {
		
		log.info("Delete the Appointment by the Appointment Id: "+id);
		return appointmentDao.deleteAppointment(id);
	}

	
	public String updateAppointmentByObj(Appointment obj,int id ) {
		
				
		Optional<Appointment> existingAppointment = appointmentDao.viewAppointmentById(id);
		
		Date newdate = obj.getAppointmentdate();
		int newtimeslot = obj.getTimeslot();
		int doctorid=obj.getDoctorid();
		
		int indexToBook = newtimeslot-9;
		if(newtimeslot>13)
		{
			indexToBook--;
		}

		log.info("In the service method of update appointment "+id+"  "+newdate+" "+newtimeslot+"  "+doctorid);

		DoctorAvailability dummy = appointmentDao.viewAvailabilitybyDoctor(doctorid,newdate);

		log.info("The dummy values is "+dummy);

		String rsslot = dummy.getTimeslot();
		int availId=dummy.getId();
		
		log.info("Before updating the timeslot is "+rsslot);
		log.info("The given timeslot is "+newtimeslot);

		String upting = parseTimeSlot(indexToBook,rsslot);
				

		appointmentDao.updatAvailabilityById(availId,newdate,upting);
		
		existingAppointment.get().setAppointmentdate(obj.getAppointmentdate());
		existingAppointment.get().setDoctorid(obj.getDoctorid());
		existingAppointment.get().setDoctorname(obj.getDoctorname());
		existingAppointment.get().setNote(obj.getNote());
		existingAppointment.get().setPatientid(obj.getPatientid());
		existingAppointment.get().setPatientname(obj.getPatientname());
		existingAppointment.get().setStatus(obj.getStatus());
		existingAppointment.get().setTimeslot(obj.getTimeslot());

		return appointmentDao.updateAppointmentByObj(existingAppointment.get());
	}
	
	
	
	public String parseTimeSlot(int indexToBook ,String rsslot )
	{
		String upting = "";
		log.info("The time slot is "+rsslot);
		
		for(int i=0;i<8;i++)
		{
			if(indexToBook==i)
			{
				upting=upting+'F'; 
			}
			else {
				upting=upting+rsslot.charAt(i);
			}
		}
		
		return upting;
	}

	
	public List<Appointment> viewUpcomingAppointmentbyDoctor(int doctorId) {
		
		log.info("Fetch the upcoming Appointments of Doctor with Doctor Id: "+doctorId);
		return appointmentDao.viewUpcomingAppointmentbyDoctor(doctorId);
	}
	
	public List<Appointment> viewAppointmentsByPatient(int patientId) {
		
		log.info("Fetch the upcoming Appointments of Patient with Patient Id: "+patientId);
		return appointmentDao.viewAppointmentsByPatient(patientId);
	}

}
