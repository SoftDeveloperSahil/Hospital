package com.hospital.dao;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hospital.entity.Patient;
import com.hospital.exception_handler.NoRecord;
import com.hospital.repository.PatientRepository;

@Repository
public class PatientDao {

	private final PatientRepository patientRepository;

	@Autowired
	public PatientDao(PatientRepository patientRepository) {
		this.patientRepository = patientRepository;
	}

	// -------------save---------------------
	public Patient save(Patient patient) {
		if (patientRepository.findByPhone(patient.getPhone()).isPresent())
			throw new NoRecord("Phone is present DataBase!");
		else if (patientRepository.findByEmail(patient.getEmail()).isPresent())
			throw new NoRecord("Email is present DataBase!");
		else 
			return patientRepository.save(patient);

	}

	// -------------saveAll---------------------
	public List<Patient> saveAll(List<Patient> patientList) {
		if (patientList.size() > 0) {
			return patientRepository.saveAll(patientList);
		} else {
			throw new NoRecord("Please insert the data");
		}
	}

	// -------------FindAll---------------------
	public List<Patient> fetchAll() {
		List<Patient> patientList = patientRepository.findAll();

		if (patientList.size() > 0) {
			return patientList;
		} else {
			throw new NoRecord("No Recorde in DataBase!");
		}
	}

	// -------------findById---------------------
	public Patient fetchById(Integer id) {
		Optional<Patient> patientOpt = patientRepository.findById(id);

		if (patientOpt.isPresent()) {
			return patientOpt.get();
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// --------------------findByPhone------------------------
	public Patient fetchByPhone(Long phone) {
		Optional<Patient> patientOpt = patientRepository.findByPhone(phone);

		if (patientOpt.isPresent()) {
			return patientOpt.get();
		} else {
			throw new NoRecord("Phone is Not Found");
		}
	}

	// --------------------findByAgeGreaterThen------------------------
	public List<Patient> fetchByAgeGreaterThen(Integer age) {
		List<Patient> patientList = patientRepository.findByAgeGreaterThan(age);

		if (patientList.isEmpty()) {
			throw new NoRecord("No Patient is persent age = " + age + "Found");
		} else {
			return patientList;
		}
	}

	// --------------------findByAppointment------------------------
	public Patient fetchByAppointment(Integer id) {
		Optional<Patient> patientOpt = patientRepository.getByAppointment(id);

		if (patientOpt.isPresent()) {
			return patientOpt.get();
		} else {
			throw new NoRecord("Appointmentis Not Found!");
		}
	}

	// --------------------findByMedicalRecords------------------------
	public Patient fetchByMedicalRecords(Integer id) {
		Optional<Patient> patientOpt = patientRepository.getByMadicalRecord(id);

		if (patientOpt.isPresent()) {
			return patientOpt.get();
		} else {
			throw new NoRecord("MedicalRecord is Not Found!");
		}
	}

	// -------------Update---------------------
	public Patient update(Patient patient) {
		if (patient.getPatientId() == 0) {
			throw new NoRecord("Id is is Mandatory");
		}
		Optional<Patient> dptOpt = patientRepository.findById(patient.getPatientId());

		if (dptOpt.isPresent()) {
			return patientRepository.save(patient);
		} else {
			throw new NoRecord("Id is Not Found!");
		}
	}

	// -------------Delete---------------------
	public String delete(Patient patient) {
		patientRepository.delete(patient);
		return "Successfully";
	}

}
