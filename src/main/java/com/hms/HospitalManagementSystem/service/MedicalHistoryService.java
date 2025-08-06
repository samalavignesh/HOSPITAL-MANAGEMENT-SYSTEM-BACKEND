package com.hms.HospitalManagementSystem.service;
 
import java.io.IOException;
import java.util.List;
import java.util.Optional;
 
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hms.HospitalManagementSystem.dao.MedicalHistoryDAO;
import com.hms.HospitalManagementSystem.model.MedicalHistory;

import lombok.extern.slf4j.Slf4j;
 
 
@Service
@Slf4j
public class MedicalHistoryService {
	@Autowired
	MedicalHistoryDAO mhDAO;
	public List<MedicalHistory> getAll() {
		log.info("Fetching all Medical History");
		return mhDAO.getAll();
	}
 
	public String createHistory(MedicalHistory historyObj, MultipartFile image) {
	    log.info("Creating the Medical History with image");
 
	    try {
	        // Example: Save image to local file system or convert to byte array
	        if (image != null && !image.isEmpty()) {
	            byte[] imageBytes = image.getBytes();
	            historyObj.setImagename(image.getOriginalFilename());
	    		historyObj.setImagetype(image.getContentType());
	            historyObj.setImagedata(imageBytes); // Assuming your MedicalHistory model has a field like `private byte[] imageData;`
	        }
 
	       log.info("Entered the create history function: " + historyObj);
	        return mhDAO.creatHistory(historyObj);
	    } catch (IOException e) {
	        e.printStackTrace();
	        return "Error while processing image";
	    }
	}
 
	public String updateHistory(int id ,MedicalHistory historyObj, MultipartFile image) {
		
		Optional<MedicalHistory> existingHistory = mhDAO.getByHistoryId(id);
		
		if(existingHistory.isPresent())
		{
			existingHistory.get().setDocassigned(historyObj.getDocassigned());
			existingHistory.get().setAppointmentid(historyObj.getAppointmentid());
			existingHistory.get().setNotes(historyObj.getNotes());
			existingHistory.get().setPatientid(historyObj.getPatientid());
			existingHistory.get().setTreateddate(historyObj.getTreateddate());
			existingHistory.get().setPrescription(historyObj.getPrescription());
		}
		 try {

			 if (image != null && !image.isEmpty()) {
		            byte[] imageBytes = image.getBytes();
		            historyObj.setImagename(image.getOriginalFilename());
		    		historyObj.setImagetype(image.getContentType());
		            historyObj.setImagedata(imageBytes); // Assuming your MedicalHistory model has a field like `private byte[] imageData;`
		        }
 
		        log.info("Entered the create history function: " + historyObj);
		        existingHistory.get().setImagename(historyObj.getImagename());
		        existingHistory.get().setImagedata(historyObj.getImagedata());
		        existingHistory.get().setImagetype(historyObj.getImagetype());
		        return mhDAO.updateHistory(existingHistory.get());
		    } catch (IOException e) {
		        e.printStackTrace();
		        return "Error while processing image";
		    }
	}
 
	public String deleteHistory(int historyId) {
		log.info("Delete the Medical History by History Id: "+historyId);
		return mhDAO.deleteHistory(historyId);
	}
 
	public List<MedicalHistory> getPatientHistory(int id) {
		log.info("Fetching the Patient Medical History of Patient Id: "+id);
		return mhDAO.getPatientHistory(id);
	}
 
	public Optional<MedicalHistory> getByHistoryId(int id) {
		log.info("Fetching the Medical History by History Id: "+id);
		return mhDAO.getByHistoryId(id);
	}
 
}