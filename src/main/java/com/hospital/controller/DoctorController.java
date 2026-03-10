package com.hospital.controller;


import java.util.Arrays;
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
import com.hospital.entity.Doctor;
import com.hospital.service.DoctorService;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

	private final DoctorService service;

	@Autowired
	public DoctorController(DoctorService service) {
		this.service = service;
	}

	// ----------------save--------------------
	@PostMapping
	public ResponseEntity<ResponseStructure<Doctor>> saveDoctor(@RequestBody Doctor dpt) {
		return service.saveDepartment(dpt);
	}

	// ----------------saveAll--------------------

	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Doctor>>> saveAllDoctor(@RequestBody List<Doctor> dptList) {
		return service.saveAllDepartment(dptList);
	}

	// ----------------FindAll--------------------
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Doctor>>> findAll() {
		return service.findAllDoctor();
	}

	// ----------------FindById--------------------
	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Doctor>> findDoctorById(@PathVariable Integer id) {
		return service.findDoctorById(id);
	}

	// ----------------FindByDepartmentName--------------------
	@GetMapping("/specialization/{name}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> findDoctorBySpecialization(@PathVariable String name) {
		return service.findBySpecialization(name);
	}

	@GetMapping("/departmentId/{id}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> findDoctorByDepartment(@PathVariable Integer id) {
		return service.findByDepartment(id);
	}

	@GetMapping("/patientId/{id}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> findDoctorByPatient(@PathVariable Integer id) {
		return service.findByPatient(id);
	}

	@GetMapping("/appointmentId/{id}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> findDoctorByAppointment(@PathVariable Integer id) {
		return service.findByAppointment(id);
	}

	@GetMapping("/available/{days}")
	public ResponseEntity<ResponseStructure<List<Doctor>>> findDoctorByAvailable(
	        @PathVariable String days) {
		List<String> day = Arrays.stream(days.split(",")).toList();
		System.out.println(day);
	    return service.findByAvalable(day);
	}

	// ----------------update--------------------
	@PutMapping
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(@RequestBody Doctor dr) {
		return service.updateDoctor(dr);
	}

	// ----------------Delete--------------------
	@DeleteMapping
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(@RequestBody Doctor dr) {
		return service.deleteDoctor(dr);
	}

}
