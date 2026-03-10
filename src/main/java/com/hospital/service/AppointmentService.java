package com.hospital.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hospital.dao.AppointmentDao;
import com.hospital.dto.ResponseStructure;
import com.hospital.dto.Status;
import com.hospital.entity.Appointment;

@Service
public class AppointmentService {

	@Autowired
	private AppointmentDao dao;

	// ----------------Save-------------------
	public ResponseEntity<ResponseStructure<Appointment>> save(Appointment patient) {
		ResponseStructure<Appointment> structure = new ResponseStructure<Appointment>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Department Save In DataBase!");
		structure.setData(dao.save(patient));

		return new ResponseEntity<ResponseStructure<Appointment>>(structure, HttpStatus.CREATED);
	}

	// ----------------Save All-------------------
	public ResponseEntity<ResponseStructure<List<Appointment>>> saveAll(List<Appointment> appointList) {
		ResponseStructure<List<Appointment>> structure = new ResponseStructure<List<Appointment>>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Department Save In DataBase!");
		structure.setData(dao.saveAll(appointList));

		return new ResponseEntity<ResponseStructure<List<Appointment>>>(structure, HttpStatus.CREATED);
	}

	// ----------------FindAll-------------------
	public ResponseEntity<ResponseStructure<List<Appointment>>> findAll() {
		ResponseStructure<List<Appointment>> structure = new ResponseStructure<List<Appointment>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase!");
		structure.setData(dao.fetchAll());

		return new ResponseEntity<ResponseStructure<List<Appointment>>>(structure, HttpStatus.OK);
	}

	// ----------------FindById-------------------
	public ResponseEntity<ResponseStructure<Appointment>> findById(Integer id) {
		ResponseStructure<Appointment> structure = new ResponseStructure<Appointment>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Id Record In DataBase!");
		structure.setData(dao.fetchById(id));

		return new ResponseEntity<ResponseStructure<Appointment>>(structure, HttpStatus.OK);
	}

	// ----------------FindByDoctor-------------------
	public ResponseEntity<ResponseStructure<List<Appointment>>> findByDoctor(Integer id) {
		ResponseStructure<List<Appointment>> structure = new ResponseStructure<List<Appointment>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase By DoctorId!");
		structure.setData(dao.fetchByDoctor(id));

		return new ResponseEntity<ResponseStructure<List<Appointment>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByDate-------------------
	public ResponseEntity<ResponseStructure<List<Appointment>>> findByDate(LocalDate date) {
		ResponseStructure<List<Appointment>> structure = new ResponseStructure<List<Appointment>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase By Date!");
		structure.setData(dao.fetchByDate(date));

		return new ResponseEntity<ResponseStructure<List<Appointment>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByPatient-------------------
	public ResponseEntity<ResponseStructure<List<Appointment>>> findByPatient(Integer id) {
		ResponseStructure<List<Appointment>> structure = new ResponseStructure<List<Appointment>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase By PatientId!");
		structure.setData(dao.fetchByPatient(id));

		return new ResponseEntity<ResponseStructure<List<Appointment>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByStatus-------------------
	public ResponseEntity<ResponseStructure<List<Appointment>>> findByStatus(Status status) {
		ResponseStructure<List<Appointment>> structure = new ResponseStructure<List<Appointment>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase By status!");
		structure.setData(dao.fetchByStatus(status));

		return new ResponseEntity<ResponseStructure<List<Appointment>>>(structure, HttpStatus.OK);
	}

	// -----------------------update--------------------
	public ResponseEntity<ResponseStructure<Appointment>> update(Appointment appoint) {
		ResponseStructure<Appointment> structure = new ResponseStructure<Appointment>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Record is Updated In DataBase!");
		structure.setData(dao.update(appoint));

		return new ResponseEntity<ResponseStructure<Appointment>>(structure, HttpStatus.CREATED);
	}

	// -----------------------delete--------------------
	public ResponseEntity<ResponseStructure<String>> delete(Appointment appoint) {
		ResponseStructure<String> structure = new ResponseStructure<String>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Record is delete In DataBase!");
		structure.setData(dao.delete(appoint));

		return new ResponseEntity<ResponseStructure<String>>(structure, HttpStatus.OK);
	}

}
