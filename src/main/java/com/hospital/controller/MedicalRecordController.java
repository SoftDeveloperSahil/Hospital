package com.hospital.controller;

import java.time.LocalDate;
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
import com.hospital.entity.MedicalRecord;
import com.hospital.service.MedicalRecordService;

@RestController
@RequestMapping("/api/medicalRecord")
public class MedicalRecordController {

	private final MedicalRecordService medicalRecordService;

	@Autowired
	public MedicalRecordController(MedicalRecordService medicalRecordService) {
		this.medicalRecordService = medicalRecordService;
	}

	// -------------------save------------------------
	@PostMapping
	public ResponseEntity<ResponseStructure<MedicalRecord>> saveAppointment(@RequestBody MedicalRecord appoint) {
		return medicalRecordService.save(appoint);
	}

	// -------------------saveAll----------------------
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> saveAllAppointment(
			@RequestBody List<MedicalRecord> appoints) {
		return medicalRecordService.saveAll(appoints);
	}

	// -----------------fetchAll-----------------------
	@GetMapping
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findAll() {
		return medicalRecordService.findAll();
	}

	// ------------------fetchById----------------------
	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<MedicalRecord>> findById(@PathVariable Integer id) {
		return medicalRecordService.findById(id);
	}

	
	// --------------------fetchByDoctor---------------
	@GetMapping("/doctor/{id}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findByDoctor(@PathVariable Integer id) {
		return medicalRecordService.findByDoctor(id);
	}

	// --------------------fetchByPatient---------------
	@GetMapping("/patient/{id}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findByPatient(@PathVariable Integer id) {
		return medicalRecordService.findByPatient(id);
	}

	// --------------------fetchByDate---------------
	@GetMapping("/date/{date}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findByDate(@PathVariable LocalDate date) {
		return medicalRecordService.findByDate(date);
	}
	// --------------------fetchByDate---------------
	@GetMapping("/appointment/{id}")
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findBy(@PathVariable Integer id) {
		return medicalRecordService.findByAppointment(id);
	}

}
