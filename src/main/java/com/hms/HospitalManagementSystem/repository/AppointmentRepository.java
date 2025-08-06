package com.hms.HospitalManagementSystem.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.hms.HospitalManagementSystem.model.Appointment;

import jakarta.transaction.Transactional;


@Repository
public interface AppointmentRepository extends JpaRepository<Appointment,Integer> {
	


    @Modifying
    @Transactional
    @Query(value = "UPDATE appointment SET appointmentdate = :newdate,timeslot=:newtimeslot  WHERE appointmentid = :id", nativeQuery = true)
    int updateAppointment(@Param("id") int id, @Param("newdate") Date newdate,@Param("newtimeslot") int newtimeslot);

    @Modifying
    @Transactional
    @Query(value = "UPDATE appointment SET status='cancelled' WHERE appointmentid = :id", nativeQuery = true)
	public int cancelAppointment(@Param("id") int id);
	
    
    @Modifying
    @Transactional
    @Query(value = "UPDATE appointment SET status='completed' WHERE appointmentid = :id", nativeQuery = true)
	public int completedAppointment(@Param("id") int id);
    
    public List<Appointment> findByDoctorid(int doctorid);

	List<Appointment> findByDoctoridOrderByAppointmentdateDesc(int doctorId);

	@Query(value = "select * from appointment where doctorid=:doctorId and appointmentdate>=current_date order by appointmentdate", nativeQuery = true)
	List<Appointment> viewUpcomingAppointmentbyDoctor(@Param("doctorId") int doctorId);
	
	@Query(value = "select * from appointment where patientid=:patientId order by appointmentdate desc", nativeQuery = true)
	List<Appointment> viewAppointmentsByPatient(@Param("patientId") int patientId);

    

}
