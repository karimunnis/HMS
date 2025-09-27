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
import com.project.hms.service.DoctorService;

@RestController
@RequestMapping("/doctors")
public class DoctorController {
	private DoctorService service;

	public DoctorController(DoctorService service) {
		super();
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<?> saveDoctor(@RequestBody Doctor doctor) {
		Doctor obj = service.saveDoctor(doctor);
		if (obj != null) {
			return new ResponseEntity<>("Doctor added Successfully", HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>("Error in adding of doctor", HttpStatus.FORBIDDEN);
		}

	}

	@GetMapping
	public ResponseEntity<?> findAllDoctors() {
		List<Doctor> doctors = service.findAllDoctors();
		if (doctors.size() != 0) {
			return new ResponseEntity<>(doctors, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(" No doctors found", HttpStatus.NO_CONTENT);
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> findDoctorById(@PathVariable int id) {
		Doctor doctor = service.findDoctorById(id);
		if (doctor.getId() != 0) {
			return new ResponseEntity<>(doctor, HttpStatus.FOUND);
		} else {
			return new ResponseEntity<>("Invalid doctor id", HttpStatus.NOT_FOUND);
		}
	}

	@PutMapping
	public ResponseEntity<?> updateDoctor(@RequestBody Doctor doctor) {
		Doctor find = service.findDoctorById(doctor.getId());
		if (find.getId() != 0) {
			Doctor obj = service.saveDoctor(doctor);
			if (obj != null) {
				return new ResponseEntity<>("Doctor updated Successfully", HttpStatus.ACCEPTED);
			} else {
				return new ResponseEntity<>("Error in updating of doctor", HttpStatus.FORBIDDEN);
			}
		} else {
			return new ResponseEntity<>("Invalid doctor id", HttpStatus.BAD_REQUEST);
		}

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteDoctor(@PathVariable int id) {
		Doctor find = service.findDoctorById(id);
		if (find.getId() != 0) {
			service.deleteDoctor(id);
			return new ResponseEntity<>("Doctor deleted Successfully", HttpStatus.ACCEPTED);
		} else {
			return new ResponseEntity<>("Invalid doctor id", HttpStatus.BAD_REQUEST);
		}

	}
}
