package com.hospital.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.dto.ResponseStructure;
import com.hospital.entity.Prescription;
import com.hospital.service.PrescriptionService;

@RestController
@RequestMapping("/api/prescription")
public class PerscriptionController {

	private final PrescriptionService service;

	@Autowired
	public PerscriptionController(PrescriptionService service) {
		this.service = service;
	}

	// ----------------save--------------------
	@PostMapping
	public ResponseEntity<ResponseStructure<Prescription>> saveDoctor(@RequestBody Prescription pt) {
		return service.save(pt);
	}

	// ----------------saveAll--------------------

	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Prescription>>> saveAllDoctor(@RequestBody List<Prescription> ptList) {
		return service.saveAll(ptList);
	}

	// ----------------FindAll--------------------
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Prescription>>> findAll() {
		return service.findAll();
	}

	// ----------------FindById--------------------
	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Prescription>> findById(@PathVariable Integer id) {
		return service.findById(id);
	}

	// ----------------FindById--------------------
	@GetMapping("/medicalRecord/{id}")
	public ResponseEntity<ResponseStructure<Prescription>> findByMedicalRecord(@PathVariable Integer id) {
		return service.findById(id);
	}

	// ----------------FindByPatient-------------
	@GetMapping("/patient/{id}")
	public ResponseEntity<ResponseStructure<List<Prescription>>> findByPatient(@PathVariable Integer id) {
		return service.findByPatient(id);
	}

}
