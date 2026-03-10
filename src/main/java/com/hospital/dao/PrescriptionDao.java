package com.hospital.dao;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hospital.entity.Prescription;
import com.hospital.exception_handler.NoRecord;
import com.hospital.repository.MedicalRecordRepository;
import com.hospital.repository.PrescriptionRepository;

@Repository
public class PrescriptionDao {

	private final PrescriptionRepository perscriptionRepository;

	private final MedicalRecordRepository medicalRecordRepository;

	@Autowired
	public PrescriptionDao(PrescriptionRepository perscriptionRepository,
			MedicalRecordRepository medicalRecordRepository) {
		this.perscriptionRepository = perscriptionRepository;
		this.medicalRecordRepository = medicalRecordRepository;
	}

	// -------------save-----------------
	public Prescription save(Prescription perscription) {
		if (medicalRecordRepository.findById(perscription.getMedicalRecord().getRecordId()).isPresent()) {
			perscription.setMedicalRecord(medicalRecordRepository.findById(perscription.getMedicalRecord().getRecordId()).get());;
			return perscriptionRepository.save(perscription);
		} else {
			throw new NoRecord("Medical Record  not found!");
		}
	}

	// ------------- saveAll -----------------
	public List<Prescription> saveAll(List<Prescription> perscriptions) {

		for (Prescription perscription : perscriptions) {

			int recordId = perscription.getMedicalRecord().getRecordId();

			if (!medicalRecordRepository.existsById(recordId)) {
				throw new NoRecord("Medical Record not found for recordId : " + recordId);
			}
		}

		return perscriptionRepository.saveAll(perscriptions);
	}

	// ------------ findAll--------------------
	public List<Prescription> findAll() {
		List<Prescription> list = perscriptionRepository.findAll();
		if (!list.isEmpty()) {
			return list;
		} else {
			throw new NoRecord("No Record in DataBase!");
		}
	}

	// --------------findById------------------
	public Prescription findById(Integer id) {
		Optional<Prescription> opt = perscriptionRepository.findById(id);
		if (opt.isPresent()) {
			return opt.get();
		} else {
			throw new NoRecord(id + " Id is not Present in DataBase!");
		}
	}

	// --------------findByMedicalRecord------------------
	public Prescription findByMedicalRecord(Integer id) {
		Optional<Prescription> opt = perscriptionRepository.findByMedicalRecord(id);
		if (opt.isPresent()) {
			return opt.get();
		} else {
			throw new NoRecord(id + " Id is not Present in DataBase!");
		}
	}
	
	//--------------findByPatient-------------------------
	public List<Prescription> findByPatient(Integer id){
		List<Prescription> list = perscriptionRepository.findByPatient(id);
		if(!list.isEmpty()) {
			return list;
		}
		else {
			throw new NoRecord("No perscription record is persent!");
		}
	}
	

}
