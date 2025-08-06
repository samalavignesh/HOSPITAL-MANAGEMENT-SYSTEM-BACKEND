package com.hms.HospitalManagementSystem.repository;

import java.sql.Date;
//import java.util.List;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hms.HospitalManagementSystem.model.DoctorAvailability;

import jakarta.transaction.Transactional;

public interface DSRepository extends JpaRepository<DoctorAvailability,Integer>{
	

	@Query(value="select * from availability where doctorid=:doctorId and date=:tdate",nativeQuery=true)
	public DoctorAvailability findByDoctor(@Param("doctorId")int doctorId,@Param("tdate") Date tdate);
	
	
	
	
	@Query(value = "SELECT * FROM availability WHERE doctorid = :doctorId AND date BETWEEN CURDATE() AND DATE_ADD(CURDATE(), INTERVAL 6 DAY) order by date", nativeQuery = true)
	public List<DoctorAvailability> findAvailabilityNext7Days(@Param("doctorId") int doctorId);
	
	
	
	@Query(value="select * from availability where doctorid=:docid and date=:tdate",nativeQuery=true)
	public DoctorAvailability viewAvailabilitybyDoctor(@Param("docid") int docid,@Param("tdate") Date tdate);
	
    @Modifying
    @Transactional
	@Query(value="update availability set timeslot=:newtimeslot where doctorid=:docid and date=:tad",nativeQuery=true)
	public int updateAvailability(@Param("newtimeslot") String newtimeslot,@Param("docid") int avid,@Param("tad") Date tad );


    @Modifying
    @Transactional
	@Query(value="update availability set timeslot=:upting,date=:newdate where id=:availId",nativeQuery=true)    
	public int updatAvailabilityById(@Param("availId")  int availId, @Param("newdate")  Date newdate,@Param("upting") String upting);
	
	
}
