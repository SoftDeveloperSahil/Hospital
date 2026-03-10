package com.hospital.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospital.entity.Patient;

public interface PatientRepository  extends JpaRepository<Patient,Integer > {

	Optional<Patient> findByPhone(Long phone);
	
	List<Patient> findByAgeGreaterThan(Integer age);
	
	@Query("select a.patient from Appointment a where a.appointmentId=?1")
	Optional<Patient> getByAppointment(Integer id);
	
	@Query("select mr.patient from MedicalRecord mr where mr.recordId=?1")
	Optional<Patient> getByMadicalRecord(Integer id);

	Optional<Patient> findByEmail(String  email);

}
