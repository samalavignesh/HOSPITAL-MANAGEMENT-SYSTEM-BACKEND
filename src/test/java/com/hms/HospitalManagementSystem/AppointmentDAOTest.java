package com.hms.HospitalManagementSystem;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import com.hms.HospitalManagementSystem.dao.AppointmentDAO;
import com.hms.HospitalManagementSystem.dao.DSDAO;
import com.hms.HospitalManagementSystem.dao.DoctorManagementDAO;
import com.hms.HospitalManagementSystem.model.Appointment;
import com.hms.HospitalManagementSystem.model.DoctorAvailability;
import com.hms.HospitalManagementSystem.model.DoctorManagement;



@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({AppointmentDAO.class,DoctorManagementDAO.class,DSDAO.class})
public class AppointmentDAOTest {
	
	@Autowired
	AppointmentDAO appointDao;
	
	@Autowired
	DoctorManagementDAO docDao;
	
	@Autowired
	DSDAO dsDao;
	
	@Test
	public void testSaveAppointment() {
		System.out.println("Calling the testSaveAppointment...");
		
		Date d1 = Date.valueOf("2025-06-10");
		
		Appointment appObj=new Appointment(590,48,304,"appointment regarding cold","scheduled",d1,10);
		appointDao.addAppointment(appObj);
		
		Optional<Appointment> appObj2=appointDao.viewAppointmentById(590);
		if(appObj2.isPresent())
		{
			int pid = appObj2.get().getPatientid();
			assertEquals(pid,48);
//			assertEquals(pid,60);
		}
	}
	
	@Test 
	public void testCompleted() {
		
		Date d1 = Date.valueOf("2025-06-02");
		Appointment appObj=new Appointment(590,48,304,"appointment regarding cold","scheduled",d1,10);
		appointDao.addAppointment(appObj);
		System.out.println("Calling the testCompleted...");
		String strReturn = appointDao.completedAppointment(590);
		
		assertEquals("Appointment status Updated to Completed",strReturn);
		
	}
	
	@Test 
	public void testCancelled() {
		
		Date d1 = Date.valueOf("2025-06-02");
		Appointment appObj=new Appointment(590,48,304,"appointment regarding cold","scheduled",d1,10);
		appointDao.addAppointment(appObj);
		System.out.println("Calling the testCompleted...");
		String strReturn = appointDao.cancelAppointment(590);
		
		assertEquals("Appointment status Updated to Cancelled",strReturn);
		
	}
	
	@Test
	public void testUpdateAppointment() {
		
		Date d1 = Date.valueOf("2025-06-02");
		Date newdate=Date.valueOf("2025-06-10");
		Appointment appObj=new Appointment(590,48,304,"appointment regarding cold","scheduled",d1,10);
		appointDao.addAppointment(appObj);
		System.out.println("Calling the testCompleted...");
		String strReturn = appointDao.updateAppointment(590, newdate, 14, 304);
		
		assertEquals("Appointment Updated Successfully",strReturn);
		
	}
	
	
	@Test
	public void testGetDomains() {
		
		DoctorManagement d1=new DoctorManagement(13,"praneeth","praneeth@gmail,com","123",12221,"neurologist",5,"mbbs","chennai");
		docDao.insertdoctor(d1);
		List<String> str=appointDao.getDomains();
		System.out.println("The resulted data is "+str);
		List<String> expected = new ArrayList<>();
		expected.add("neurologist");
		expected.add("cardiologist");
		expected.add("nephrologist");
		
		assertEquals(expected,str);
	}
	
	@Test
	public void testViewAppointmentByDoctor() {
	    Date d1 = Date.valueOf("2025-06-12");
	    Appointment app1 = new Appointment(601, 51, 801, "consultation", "scheduled", d1, 9);
	    Appointment app2 = new Appointment(602, 52, 801, "check-up", "scheduled", d1, 10);

	    appointDao.addAppointment(app1);
	    appointDao.addAppointment(app2);

	    List<Appointment> result = appointDao.viewAppointnentbyDoctor(801);

	    assertEquals(2, result.size());
	    assertEquals("consultation", result.get(0).getNote());
	}




	@Test
	public void testViewAvailabilityByDoctor() {
	    DoctorAvailability availability = new DoctorAvailability();
	    availability.setDoctorid(301);
	    availability.setDate(Date.valueOf("2025-06-10"));
	    availability.setTimeslot("TTFTTFTT");  // example pattern

	    dsDao.addAv(availability);

	    DoctorAvailability result = appointDao.viewAvailabilitybyDoctor(301, Date.valueOf("2025-06-10"));

	    assertEquals("TTFTTFTT", result.getTimeslot());
	}

	

}
