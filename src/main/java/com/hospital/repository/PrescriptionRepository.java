package com.hospital.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospital.entity.Prescription;

public interface PrescriptionRepository  extends JpaRepository<Prescription, Integer> {
	
	@Query("select p from Perscription p where p.medicalRecord.recordId=?1")
	Optional<Prescription> findByMedicalRecord(Integer id);

	@Query("select p from Perscription p join p.medicalRecord m join m.patient pa where pa.patientId = ?1")
	List<Prescription> findByPatient(Integer id);

}
