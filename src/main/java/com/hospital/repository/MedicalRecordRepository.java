package com.hospital.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospital.entity.MedicalRecord;

public interface MedicalRecordRepository  extends JpaRepository<MedicalRecord, Integer> {

	@Query("select m from MedicalRecord m where m.doctor.doctorId=?1")
	List<MedicalRecord> findByDoctor(Integer id);
	@Query("select m from MedicalRecord m where m.patient.patientId=?1")
	List<MedicalRecord> findByPatient(Integer id);

	@Query("select m from MedicalRecord m join m.patient p join p.appointments a where a.appointmentId = ?1")
	List<MedicalRecord> findByAppointment(Integer id);

	@Query("select m from MedicalRecord m where m.date=?1")
	List<MedicalRecord> findByVisitDate(LocalDate date);

}
