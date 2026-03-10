package com.hospital.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hospital.dto.Status;
import com.hospital.entity.Appointment;
import com.hospital.exception_handler.NoRecord;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.PatientRepository;

import jakarta.transaction.Transactional;

@Repository
public class AppointmentDao {

	@Autowired
	private AppointmentRepository appointmentRepository;

	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	private PatientRepository patientRepository;

	// -------------save---------------------
	public Appointment save(Appointment appoint) {

		if (doctorRepository.findById(appoint.getDoctor().getDoctorId()).isEmpty()) {
			throw new NoRecord("doctor is not avalable!");
		}

		if (patientRepository.findById(appoint.getPatient().getPatientId()).isEmpty()) {
			throw new NoRecord("Patient is not Found!");
		}

		if (appoint.getAppointmentDateTime().isBefore(LocalDateTime.now())) {
			throw new NoRecord("Not enter the pastdate!");
		}

		List<Appointment> list = appointmentRepository.findByDoctor(appoint.getDoctor().getDoctorId());
		for (Appointment a : list) {
			if (a.getAppointmentDateTime().equals(appoint.getAppointmentDateTime())) {
				throw new NoRecord("doctor is not avalable on this date!");
			}
		}

		List<Appointment> list2 = appointmentRepository.findByDoctor(appoint.getPatient().getPatientId());
		for (Appointment a : list2) {
			if (a.getAppointmentDateTime().toLocalDate().equals(appoint.getAppointmentDateTime().toLocalDate())) {
				throw new NoRecord("All ready exist!");
			}
		}
		appoint.setDoctor(doctorRepository.findById(appoint.getDoctor().getDoctorId()).get());
		appoint.setPatient(patientRepository.findById(appoint.getPatient().getPatientId()).get());
		return appointmentRepository.save(appoint);
	}

	// -------------saveAll---------------------
	@Transactional
	public List<Appointment> saveAll(List<Appointment> appointments) {
		List<Appointment> savedAppointments = new ArrayList<>();

		for (Appointment appointment : appointments) {
			savedAppointments.add(save(appointment)); // throws exception → rollback
		}

		return savedAppointments;
	}

	// -------------FindAll---------------------
	public List<Appointment> fetchAll() {
		List<Appointment> appointmentList = appointmentRepository.findAll();

		if (appointmentList.size() > 0) {
			return appointmentRepository.saveAll(appointmentList);
		} else {
			throw new NoRecord("No Recorde in DataBase!");
		}
	}

	// -------------findById---------------------
	public Appointment fetchById(Integer id) {
		Optional<Appointment> drOpt = appointmentRepository.findById(id);

		if (drOpt.isPresent()) {
			return drOpt.get();
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// -------------findByDate---------------------
	public List<Appointment> fetchByDate(LocalDate date) {
		List<Appointment> appointmentList = appointmentRepository.findByDay(date);

		if (!appointmentList.isEmpty()) {
			return appointmentList;
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// -------------findByPatient---------------------
	public List<Appointment> fetchByPatient(Integer id) {
		List<Appointment> drOpt = appointmentRepository.findByPatient(id);

		if (!drOpt.isEmpty()) {
			return drOpt;
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// -------------findByDoctor---------------------
	public List<Appointment> fetchByDoctor(Integer id) {
		List<Appointment> drOpt = appointmentRepository.findByDoctor(id);

		if (!drOpt.isEmpty()) {
			return drOpt;
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}
	
	// -------------findByDoctor---------------------
		public List<Appointment> fetchByStatus(Status status) {
			List<Appointment> drOpt = appointmentRepository.findByStatus(status);

			if (!drOpt.isEmpty()) {
				return drOpt;
			} else {
				throw new NoRecord("Id is Not Found");
			}
		}
	
	
	
	

	// -------------Update---------------------
	public Appointment update(Appointment appoint) {
		if (appoint.getAppointmentId() == 0) {
			throw new NoRecord("Id is is Mandatory");
		}
		Optional<Appointment> dptOpt = appointmentRepository.findById(appoint.getAppointmentId());

		if (dptOpt.isPresent()) {
			
			return appointmentRepository.save(appoint);
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// -------------Delete---------------------
	public String delete(Appointment appoint) {
		appointmentRepository.delete(appoint);
		return "Successfully";
	}

}
