package com.hospital.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hospital.dao.MedicalRecordDao;
import com.hospital.dto.ResponseStructure;
import com.hospital.entity.MedicalRecord;

@Service
public class MedicalRecordService {
	private final MedicalRecordDao dao;

	@Autowired
	public MedicalRecordService(MedicalRecordDao dao) {
		this.dao = dao;
	}

	// ----------------Save-------------------
	public ResponseEntity<ResponseStructure<MedicalRecord>> save(MedicalRecord medicalRec) {
		ResponseStructure<MedicalRecord> structure = new ResponseStructure<MedicalRecord>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("MedicalRecord Save In DataBase!");
		structure.setData(dao.save(medicalRec));

		return new ResponseEntity<ResponseStructure<MedicalRecord>>(structure, HttpStatus.CREATED);
	}

	// ----------------Save All-------------------
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> saveAll(List<MedicalRecord> medicalRecList) {
		ResponseStructure<List<MedicalRecord>> structure = new ResponseStructure<List<MedicalRecord>>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("MedicalRecord Save In DataBase!");
		structure.setData(dao.saveAll(medicalRecList));

		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(structure, HttpStatus.CREATED);
	}

	// ----------------FindAll-------------------
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findAll() {
		ResponseStructure<List<MedicalRecord>> structure = new ResponseStructure<List<MedicalRecord>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase!");
		structure.setData(dao.fetchAll());

		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(structure, HttpStatus.OK);
	}

	// ----------------FindById-------------------
	public ResponseEntity<ResponseStructure<MedicalRecord>> findById(Integer id) {
		ResponseStructure<MedicalRecord> structure = new ResponseStructure<MedicalRecord>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Record In DataBase By Id!");
		structure.setData(dao.fetchById(id));

		return new ResponseEntity<ResponseStructure<MedicalRecord>>(structure, HttpStatus.OK);
	}

	// ----------------FindByDoctor-------------------
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findByDoctor(Integer id) {
		ResponseStructure<List<MedicalRecord>> structure = new ResponseStructure<List<MedicalRecord>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase By Doctor!");
		structure.setData(dao.fetchByDoctor(id));

		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByDate-------------------
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findByDate(LocalDate date) {
		ResponseStructure<List<MedicalRecord>> structure = new ResponseStructure<List<MedicalRecord>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase Date!");
		structure.setData(dao.fetchByVisitDate(date));

		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByPatient-------------------
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findByPatient(Integer id) {
		ResponseStructure<List<MedicalRecord>> structure = new ResponseStructure<List<MedicalRecord>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase Patient!");
		structure.setData(dao.fetchByPatient(id));

		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(structure, HttpStatus.OK);
	}

	// ----------------FindByPatient-------------------
	public ResponseEntity<ResponseStructure<List<MedicalRecord>>> findByAppointment(Integer id) {
		ResponseStructure<List<MedicalRecord>> structure = new ResponseStructure<List<MedicalRecord>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase Appointment!");
		structure.setData(dao.fetchByAppointment(id));

		return new ResponseEntity<ResponseStructure<List<MedicalRecord>>>(structure, HttpStatus.OK);
	}

}
