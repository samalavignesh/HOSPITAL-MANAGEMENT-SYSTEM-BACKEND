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
import com.hms.HospitalManagementSystem.repository.DSRepository;
import com.hms.HospitalManagementSystem.service.AppointmentService;

import java.sql.Date;


@ExtendWith(MockitoExtension.class)

public class JunitTestCases {
	
	@InjectMocks
	AppointmentService appointService;
	
	@Mock
	AppointmentDAO appointDAO;
	
	@Mock
	DSRepository avRepo;

	
	@Test
	public void SaveTest() {
		
		Date d1 = Date.valueOf("2025-06-02");
		System.out.println("The date is "+d1);
		
		Appointment obj=new Appointment(234,11,501,"regarding cold","scheduled",d1,14);
		
		when(appointDAO.addAppointment(obj)).thenReturn("Registration");
		
		String stReturn = appointService.addAppointment(obj);
		
		assertEquals("Registration",stReturn);
		
		
	}
	
//	
//	@Test
//	public void UpdateTest1() {
//		
//		Date d1 = Date.valueOf("2025-06-02");
//	Appointment obj=new Appointment(234,11,501,"regarding cold","completed",d1,14);
//		
//		when(appointDAO.updateAppointment(234,d1,4)).thenReturn("updation");
//		
//		String stReturn = appointService.updateAppointment(234,d1,4);
//		
//		assertEquals("updation",stReturn);
//		
//	}
}
