package com.hospital.controller;

import java.time.LocalDate;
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
import com.hospital.dto.Status;
import com.hospital.entity.Appointment;
import com.hospital.service.AppointmentService;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {

	private final AppointmentService appointmentService;

	@Autowired
	public AppointmentController(AppointmentService appointmentService) {
		this.appointmentService = appointmentService;
	}

	// -------------------save------------------------
	@PostMapping
	public ResponseEntity<ResponseStructure<Appointment>> saveAppointment(@RequestBody Appointment appoint) {
		return appointmentService.save(appoint);
	}

	// -------------------saveAll----------------------
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Appointment>>> saveAllAppointment(
			@RequestBody List<Appointment> appoints) {
		return appointmentService.saveAll(appoints);
	}

	// -----------------fetchAll-----------------------
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Appointment>>> findAll() {
		return appointmentService.findAll();
	}

	// ------------------fetchById----------------------
	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Appointment>> findById(@PathVariable Integer id) {
		return appointmentService.findById(id);
	}

	// --------------------fetchByDoctor---------------
	@GetMapping("/doctor/{id}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> findByDoctor(@PathVariable Integer id) {
		return appointmentService.findByDoctor(id);
	}

	// --------------------fetchByPatient---------------
	@GetMapping("/patient/{id}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> findByPatient(@PathVariable Integer id) {
		return appointmentService.findByPatient(id);
	}

	// --------------------fetchByDate---------------
	@GetMapping("/date/{date}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> findByDate(@PathVariable LocalDate date) {
		return appointmentService.findByDate(date);
	}

	// --------------------fetchByDate---------------
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Appointment>>> findByStatus(@PathVariable Status status) {
		return appointmentService.findByStatus(status);
	}

	// --------------------update-------------------
	@PutMapping
	public ResponseEntity<ResponseStructure<Appointment>> updateAppointment(@RequestBody Appointment appoint) {
		return appointmentService.update(appoint);
	}

	// --------------------detele-------------------
	@DeleteMapping
	public ResponseEntity<ResponseStructure<String>> deteleAppointment(@RequestBody Appointment appoint) {
		return appointmentService.delete(appoint);
	}

}
