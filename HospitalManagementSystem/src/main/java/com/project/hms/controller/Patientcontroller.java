package com.project.hms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.hms.model.Doctor;
import com.project.hms.model.Patient;
import com.project.hms.service.PatientService;

@RestController
@RequestMapping("/patients")
public class Patientcontroller {
	private PatientService service;

	public Patientcontroller(PatientService service) {
		super();
		this.service = service;
	}
	
   @PostMapping
   public ResponseEntity<?> savePatient(@RequestBody Patient patient){
	   Patient obj=service.savePatient(patient);
	   if(obj!=null) {
		   return new ResponseEntity<>("Patient added successfully",HttpStatus.ACCEPTED);
		   
	   }
	   else {
		   return new ResponseEntity<>("Error in adding of patient ",HttpStatus.FORBIDDEN);
	   }  
   }
   @GetMapping
   public ResponseEntity<?> findAllPatients(){
	   List<Patient> patients=service.findAllPatients();
	   if(patients.size() !=0) {
		   return new ResponseEntity<>(patients,HttpStatus.FOUND); 
	   }
	   else {
		   return new ResponseEntity<>("No data found....",HttpStatus.NO_CONTENT);
   }
}
   @GetMapping("/{id}")
   public ResponseEntity<?>findPatientById(@PathVariable int id){
	   Patient obj=service.findPatientById(id);
	   if(obj.getId()!=0) {
		   return new ResponseEntity<>(obj,HttpStatus.FOUND); 
	   }
	   else {
		   return new ResponseEntity<>("Invalid Patient id....",HttpStatus.BAD_REQUEST);
	   }
   }
   @PutMapping
	public ResponseEntity<?> updatePatient(@RequestBody Patient patient) {
		Patient find = service.findPatientById(patient.getId());
		if (find.getId() != 0) {
			Patient obj = service.savePatient(patient);
			if (obj != null) {
				return new ResponseEntity<>("Patient updated Successfully", HttpStatus.ACCEPTED);
			} else {
				return new ResponseEntity<>("Error in updating of patient", HttpStatus.FORBIDDEN);
			}
		} else {
			return new ResponseEntity<>("Invalid patient id", HttpStatus.BAD_REQUEST);
		}

	}
   @DeleteMapping("/{id}")
	public ResponseEntity<?> deletePatient(@PathVariable int id) {
		Patient find = service.findPatientById(id);
		if (find.getId() != 0) {
			service.deletePatient(id);
			return new ResponseEntity<>("Patient deleted Successfully", HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>("Invalid Patient id", HttpStatus.BAD_REQUEST);
		}

	}
}