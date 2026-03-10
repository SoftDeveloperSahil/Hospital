package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hospital.dao.PrescriptionDao;
import com.hospital.dto.ResponseStructure;

import com.hospital.entity.Prescription;

@Service
public class PrescriptionService {
	private final PrescriptionDao dao;

	@Autowired
	public PrescriptionService(PrescriptionDao dao) {
		this.dao = dao;
	}
	

	// ----------------Save-------------------
	public ResponseEntity<ResponseStructure<Prescription>> save(Prescription perscription) {
		ResponseStructure<Prescription> structure = new ResponseStructure<Prescription>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("prescription Save In DataBase!");
		structure.setData(dao.save(perscription));

		return new ResponseEntity<ResponseStructure<Prescription>>(structure, HttpStatus.CREATED);
	}

	// ----------------Save All-------------------
	public ResponseEntity<ResponseStructure<List<Prescription>>> saveAll(List<Prescription> dr) {
		ResponseStructure<List<Prescription>> structure = new ResponseStructure<List<Prescription>>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("prescription Save In DataBase!");
		structure.setData(dao.saveAll(dr));

		return new ResponseEntity<ResponseStructure<List<Prescription>>>(structure, HttpStatus.CREATED);
	}

	// ----------------FindAll-------------------
	public ResponseEntity<ResponseStructure<List<Prescription>>> findAll() {
		ResponseStructure<List<Prescription>> structure = new ResponseStructure<List<Prescription>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase!");
		structure.setData(dao.findAll());

		return new ResponseEntity<ResponseStructure<List<Prescription>>>(structure, HttpStatus.OK);
	}

	// ----------------FindById-------------------
	public ResponseEntity<ResponseStructure<Prescription>> findById(Integer id) {
		ResponseStructure<Prescription> structure = new ResponseStructure<Prescription>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Id Record In DataBase!");
		structure.setData(dao.findById(id));

		return new ResponseEntity<ResponseStructure<Prescription>>(structure, HttpStatus.OK);
	}

	// ----------------FindByMedicalRecord-------------------
	public ResponseEntity<ResponseStructure<Prescription>> findByMedicalRecord(Integer id) {
		ResponseStructure<Prescription> structure = new ResponseStructure<Prescription>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Id Record In DataBase By MedicalRecord!");
		structure.setData(dao.findByMedicalRecord(id));

		return new ResponseEntity<ResponseStructure<Prescription>>(structure, HttpStatus.OK);
	}
	
	// ----------------FindByPatient-------------------
		public ResponseEntity<ResponseStructure<List<Prescription>>> findByPatient(Integer id) {
			ResponseStructure<List<Prescription>> structure = new ResponseStructure<List<Prescription>>();
			structure.setStatusCode(HttpStatus.OK.value());
			structure.setMessage("Id Record In DataBase by patient!");
			structure.setData(dao.findByPatient(id));

			return new ResponseEntity<ResponseStructure<List<Prescription>>>(structure, HttpStatus.OK);
		}


}
