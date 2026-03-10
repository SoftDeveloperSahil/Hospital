package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.dto.ResponseStructure;
import com.hospital.entity.Patient;
import com.hospital.service.PatientService;

@RestController
@RequestMapping("/api/patient")
public class PatientController {

	private final PatientService service;

	@Autowired
	public PatientController(PatientService service) {
		this.service = service;
	}

	// ----------------save--------------------
	@PostMapping
	public ResponseEntity<ResponseStructure<Patient>> saveDoctor(@RequestBody Patient pt) {
		return service.save(pt);
	}

	// ----------------saveAll--------------------

	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Patient>>> saveAllDoctor(@RequestBody List<Patient> ptList) {
		return service.saveAll(ptList);
	}

	// ----------------FindAll--------------------
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Patient>>> findAll() {
		return service.findAll();
	}

	// ----------------FindById--------------------
	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Patient>> findDoctorById(@PathVariable Integer id) {
		return service.findById(id);
	}

	// ----------------FindByPhone--------------------
	@GetMapping("/phone/{phone}")
	public ResponseEntity<ResponseStructure<Patient>> findDoctorByPhone(@PathVariable Long phone) {
		return service.findByPhone(phone);
	}

	// ----------------FindById--------------------
	@GetMapping("/age/{age}")
	public ResponseEntity<ResponseStructure<List<Patient>>> findDoctorByAgeGreaterThan(@PathVariable Integer age) {
		return service.findByAgeGreaterThan(age);
	}

	// ----------------FindByAppointment--------------------
	@GetMapping("/appointment/{id}")
	public ResponseEntity<ResponseStructure<Patient>> findDoctorByAppointment(@PathVariable Integer id) {
		return service.findByAppointment(id);
	}

	// ----------------FindByMedicalRecord--------------------
	@GetMapping("/medicalrecord/{id}")
	public ResponseEntity<ResponseStructure<Patient>> findDoctorByMedicalRecords(@PathVariable Integer id) {
		return service.findByMedicalRecords(id);
	}

	// ----------------update--------------------
	@PutMapping
	public ResponseEntity<ResponseStructure<Patient>> updateDoctor(@RequestBody Patient pt) {
		return service.update(pt);
	}

	// ----------------Delete--------------------
	@DeleteMapping
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(@RequestBody Patient pt) {
		return service.delete(pt);
	}

}
