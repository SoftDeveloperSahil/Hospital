package com.hospital.repository;


import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospital.dto.Status;
import com.hospital.entity.Appointment;

public interface AppointmentRepository  extends JpaRepository<Appointment, Integer> {
	
	@Query("select a from Appointment a where a.doctor.doctorId=?1")
	List<Appointment> findByDoctor(Integer id);

	@Query("select a from Appointment a where DATE(a.appointmentDateTime) = :date")
	List<Appointment> findByDay(LocalDate date);

	@Query("select a from Appointment a where a.patient.patientId=?1")
	List<Appointment> findByPatient(Integer id);

	List<Appointment> findByStatus(Status status);

}
