package com.hms.HospitalManagementSystem.dao;
 
import java.util.List;
import java.util.Optional;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hms.HospitalManagementSystem.model.MedicalHistory;
import com.hms.HospitalManagementSystem.repository.MedicalHistoryRepository;
 
 
@Component
public class MedicalHistoryDAO {
	@Autowired
	MedicalHistoryRepository mhRepository;
 
	public List<MedicalHistory> getAll() {
		List<MedicalHistory> li=mhRepository.findAll();
		for(MedicalHistory l:li)
		{
			System.out.println(l);
		}
		return li;
	}
 
	public String creatHistory( MedicalHistory historyObj) {
		mhRepository.save(historyObj);
		return "Inserted into the database successfully..";
	}
 
	public String updateHistory(MedicalHistory historyObj) {
		mhRepository.save(historyObj);
		return "Updated the record successfully..";
	}
 
	public String deleteHistory(int historyId) {
		mhRepository.deleteById(historyId);
		return "Deleted from the Database successsfully..";
	}
 
	public List<MedicalHistory> getPatientHistory(int id) {
		return mhRepository.findByPatientidOrderByTreateddateDesc(id);
	}
 
	public Optional<MedicalHistory> getByHistoryId(int id) {
		return mhRepository.findById(id);
	}

 
}