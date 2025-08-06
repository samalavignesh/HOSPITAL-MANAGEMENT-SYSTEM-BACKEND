package com.hms.HospitalManagementSystem;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.hms.HospitalManagementSystem.dao.AppointmentDAO;
import com.hms.HospitalManagementSystem.model.Appointment;
import com.hms.HospitalManagementSystem.model.DoctorAvailability;
import com.hms.HospitalManagementSystem.repository.DSRepository;
import com.hms.HospitalManagementSystem.service.AppointmentService;

import java.sql.Date;
import java.util.Arrays;
import java.util.List;


@ExtendWith(MockitoExtension.class)


public class AppointmentServiceTest {
	
	@InjectMocks
	AppointmentService appointService;
	
	@Mock
	AppointmentDAO appointDAO;
	
	@Mock
	DSRepository avRepo;

	
	@Test
	public void SaveTest() {
	    Date d1 = Date.valueOf("2025-06-06");
	    System.out.println("The date is " + d1);

	    Appointment obj = new Appointment(666, 11, 302, "regarding cold", "scheduled", d1, 15);

	    // Mock DoctorAvailability
	    DoctorAvailability availability = new DoctorAvailability();
	    availability.setTimeslot("TTTTTTTT"); // 8 slots
	    availability.setId(1); // optional, if needed

	    // Mock DAO methods
	    when(appointDAO.viewAvailabilitybyDoctor(302, d1)).thenReturn(availability);
	    when(appointDAO.addAppointment(obj)).thenReturn("Registration successful");

	    String stReturn = appointService.addAppointment(obj);

	    assertEquals("Registration successful", stReturn);
	}

	
	
	@Test
	public void getAppointmentByDoctorsTest() {
	    int doctorId = 11;
	    Date d1 = Date.valueOf("2025-06-06");

	    // Create mock data
	    Appointment appointment1 = new Appointment(666, doctorId, 302, "regarding cold", "scheduled", d1, 15);
	    Appointment appointment2 = new Appointment(667, doctorId, 303, "follow-up", "scheduled", d1, 20);

	    List<Appointment> mockAppointments = Arrays.asList(appointment1, appointment2);

	    // Mock the DAO method
	    when(appointDAO.viewAppointnentbyDoctor(doctorId)).thenReturn(mockAppointments);

	    // Call the service method
	    List<Appointment> result = appointService.viewAppointnentbyDoctor(doctorId);

	    // Assertions
	    assertEquals(2, result.size());
	    assertEquals("regarding cold", result.get(0).getNote());
	    assertEquals("follow-up", result.get(1).getNote());
	}
	
	@Test
	public void completedAppointmentTest() {
	    int appointmentId = 101;

	    // Mock the DAO method
	    when(appointDAO.completedAppointment(appointmentId)).thenReturn("Appointment marked as completed");

	    // Call the service method
	    String result = appointService.completedAppointment(appointmentId);

	    
	    assertEquals("Appointment marked as completed", result);
	}

	@Test
	public void cancelAppointment() {
	    int appointmentId = 101;

	    // Mock the DAO method
	    when(appointDAO.cancelAppointment(appointmentId)).thenReturn("Appointment marked as cancelled");

	    // Call the service method
	    String result = appointService.cancelAppointment(appointmentId);

	    
	    assertEquals("Appointment marked as cancelled", result);
	}

	
	

	
	
}
