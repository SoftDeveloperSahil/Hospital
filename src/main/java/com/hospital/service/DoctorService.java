package com.hospital.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hospital.dao.DoctorDao;
import com.hospital.dto.ResponseStructure;

import com.hospital.entity.Doctor;

@Service
public class DoctorService {
	private final DoctorDao dao;

	@Autowired
	public DoctorService(DoctorDao dao) {
		this.dao = dao;
	}

	// ----------------Save-------------------
	public ResponseEntity<ResponseStructure<Doctor>> saveDepartment(Doctor dr) {
		ResponseStructure<Doctor> structure = new ResponseStructure<Doctor>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Doctor Save In DataBase!");
		structure.setData(dao.saveDoctor(dr));

		return new ResponseEntity<ResponseStructure<Doctor>>(structure, HttpStatus.CREATED);
	}

	// ----------------Save All-------------------
	public ResponseEntity<ResponseStructure<List<Doctor>>> saveAllDepartment(List<Doctor> dr) {
		ResponseStructure<List<Doctor>> structure = new ResponseStructure<List<Doctor>>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Doctor Save In DataBase!");
		structure.setData(dao.saveAllDoctor(dr));

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(structure, HttpStatus.CREATED);
	}

	// ----------------FindAll-------------------
	public ResponseEntity<ResponseStructure<List<Doctor>>> findAllDoctor() {
		ResponseStructure<List<Doctor>> structure = new ResponseStructure<List<Doctor>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase!");
		structure.setData(dao.fetchAll());

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(structure, HttpStatus.OK);
	}

	// ----------------FindById-------------------
	public ResponseEntity<ResponseStructure<Doctor>> findDoctorById(Integer id) {
		ResponseStructure<Doctor> structure = new ResponseStructure<Doctor>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Id Record In DataBase By Id!");
		structure.setData(dao.fetchById(id));

		return new ResponseEntity<ResponseStructure<Doctor>>(structure, HttpStatus.OK);
	}

	// ----------------FindBySpecipication-------------------
	public ResponseEntity<ResponseStructure<List<Doctor>>> findBySpecialization(String specialization) {
		ResponseStructure<List<Doctor>> structure = new ResponseStructure<List<Doctor>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Id Record In DataBase by Specialization!");
		structure.setData(dao.fetchBySpecialization(specialization));

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByDepartment-------------------
	public ResponseEntity<ResponseStructure<List<Doctor>>> findByDepartment(Integer deptId) {
		ResponseStructure<List<Doctor>> structure = new ResponseStructure<List<Doctor>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Id Record In DataBase by Department!");
		structure.setData(dao.findDoctorInADepartment(deptId));

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByPatient-------------------
	public ResponseEntity<ResponseStructure<List<Doctor>>> findByPatient(Integer patirntId) {
		ResponseStructure<List<Doctor>> structure = new ResponseStructure<List<Doctor>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Patient is appointed with This Doctor!");
		structure.setData(dao.findDoctorByPatient(patirntId));

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByAppointment-------------------
	public ResponseEntity<ResponseStructure<List<Doctor>>> findByAppointment(Integer appointmentId) {
		ResponseStructure<List<Doctor>> structure = new ResponseStructure<List<Doctor>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("This appointment have This Doctor!");
		structure.setData(dao.findDoctorByPatient(appointmentId));

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByDays-------------------
	public ResponseEntity<ResponseStructure<List<Doctor>>> findByAvalable(List<String> days) {
		
		ResponseStructure<List<Doctor>> structure = new ResponseStructure<List<Doctor>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("This doctor are avalable in Days!");
		structure.setData(dao.findDoctorByAvalable(days));

		return new ResponseEntity<ResponseStructure<List<Doctor>>>(structure, HttpStatus.OK);
	}

	// -----------------------update--------------------
	public ResponseEntity<ResponseStructure<Doctor>> updateDoctor(Doctor dr) {
		ResponseStructure<Doctor> structure = new ResponseStructure<Doctor>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Record is Updated In DataBase!");
		structure.setData(dao.updateDoctor(dr));

		return new ResponseEntity<ResponseStructure<Doctor>>(structure, HttpStatus.CREATED);
	}

	// -----------------------delete--------------------
	public ResponseEntity<ResponseStructure<String>> deleteDoctor(Doctor dr) {
		ResponseStructure<String> structure = new ResponseStructure<String>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Record is delete In DataBase!");
		structure.setData(dao.deleteDoctor(dr));

		return new ResponseEntity<ResponseStructure<String>>(structure, HttpStatus.OK);
	}

}
