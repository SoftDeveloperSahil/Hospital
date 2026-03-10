package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hospital.dao.PatientDao;
import com.hospital.dto.ResponseStructure;

import com.hospital.entity.Patient;

@Service
public class PatientService {
	private final PatientDao dao;

	@Autowired
	public PatientService(PatientDao dao) {
		this.dao = dao;
	}

	// ----------------Save-------------------
	public ResponseEntity<ResponseStructure<Patient>> save(Patient patient) {
		ResponseStructure<Patient> structure = new ResponseStructure<Patient>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Patient Save In DataBase !");
		structure.setData(dao.save(patient));

		return new ResponseEntity<ResponseStructure<Patient>>(structure, HttpStatus.CREATED);
	}

	// ----------------Save All-------------------
	public ResponseEntity<ResponseStructure<List<Patient>>> saveAll(List<Patient> patientList) {
		ResponseStructure<List<Patient>> structure = new ResponseStructure<List<Patient>>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Patient Save In DataBase!");
		structure.setData(dao.saveAll(patientList));

		return new ResponseEntity<ResponseStructure<List<Patient>>>(structure, HttpStatus.CREATED);
	}

	// ----------------FindAll-------------------
	public ResponseEntity<ResponseStructure<List<Patient>>> findAll() {
		ResponseStructure<List<Patient>> structure = new ResponseStructure<List<Patient>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase!");
		structure.setData(dao.fetchAll());

		return new ResponseEntity<ResponseStructure<List<Patient>>>(structure, HttpStatus.OK);
	}

	// ----------------FindById-------------------
	public ResponseEntity<ResponseStructure<Patient>> findById(Integer id) {
		ResponseStructure<Patient> structure = new ResponseStructure<Patient>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Id Record In DataBase!");
		structure.setData(dao.fetchById(id));

		return new ResponseEntity<ResponseStructure<Patient>>(structure, HttpStatus.OK);
	}

	// ----------------FindByPhone-------------------
	public ResponseEntity<ResponseStructure<Patient>> findByPhone(Long phone) {
		ResponseStructure<Patient> structure = new ResponseStructure<Patient>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Phone Record In DataBase!");
		structure.setData(dao.fetchByPhone(phone));

		return new ResponseEntity<ResponseStructure<Patient>>(structure, HttpStatus.OK);
	}

	// ----------------FindByAgeGreaterThan-------------------
	public ResponseEntity<ResponseStructure<List<Patient>>> findByAgeGreaterThan(Integer age) {
		ResponseStructure<List<Patient>> structure = new ResponseStructure<List<Patient>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage(" Greater than Age Record In DataBase!");
		structure.setData(dao.fetchByAgeGreaterThen(age));

		return new ResponseEntity<ResponseStructure<List<Patient>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByAppointment-------------------
	public ResponseEntity<ResponseStructure<Patient>> findByAppointment(Integer id) {
		ResponseStructure<Patient> structure = new ResponseStructure<Patient>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("AppointmentId Record In DataBase!");
		structure.setData(dao.fetchByAppointment(id));

		return new ResponseEntity<ResponseStructure<Patient>>(structure, HttpStatus.OK);
	}

	// ----------------FindByMedicalRecords-------------------
	public ResponseEntity<ResponseStructure<Patient>> findByMedicalRecords(Integer id) {
		ResponseStructure<Patient> structure = new ResponseStructure<Patient>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("MedicalRecordId Record In DataBase!");
		structure.setData(dao.fetchByMedicalRecords(id));

		return new ResponseEntity<ResponseStructure<Patient>>(structure, HttpStatus.OK);
	}

	// -----------------------update--------------------
	public ResponseEntity<ResponseStructure<Patient>> update(Patient patient) {
		ResponseStructure<Patient> structure = new ResponseStructure<Patient>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Record is Updated In DataBase!");
		structure.setData(dao.update(patient));

		return new ResponseEntity<ResponseStructure<Patient>>(structure, HttpStatus.CREATED);
	}

	// -----------------------delete--------------------
	public ResponseEntity<ResponseStructure<String>> delete(Patient patient) {
		ResponseStructure<String> structure = new ResponseStructure<String>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Record is delete In DataBase!");
		structure.setData(dao.delete(patient));

		return new ResponseEntity<ResponseStructure<String>>(structure, HttpStatus.OK);
	}

}
