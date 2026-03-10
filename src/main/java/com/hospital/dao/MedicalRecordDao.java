package com.hospital.dao;



import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hospital.dto.Status;
import com.hospital.entity.Appointment;
import com.hospital.entity.MedicalRecord;
import com.hospital.exception_handler.NoRecord;
import com.hospital.repository.AppointmentRepository;
import com.hospital.repository.DoctorRepository;
import com.hospital.repository.MedicalRecordRepository;
import com.hospital.repository.PatientRepository;

@Repository
public class MedicalRecordDao {

	private final MedicalRecordRepository medicalRecordRepository;

	private final AppointmentRepository apppointRepository;
	
	private final DoctorRepository doctorRepository;
	
	private final PatientRepository patientRepository;

	@Autowired
	public MedicalRecordDao(MedicalRecordRepository medicalRecordRepository, AppointmentRepository apppointRepository,
			DoctorRepository doctorRepository, PatientRepository patientRepository) {
		this.medicalRecordRepository = medicalRecordRepository;
		this.apppointRepository = apppointRepository;
		this.doctorRepository = doctorRepository;
		this.patientRepository = patientRepository;
	}



	// ----------------save----------------
	public MedicalRecord save(MedicalRecord medicalRecord) {
		if(medicalRecord.getPatient() ==  null || medicalRecord.getPatient().getPatientId() ==0) throw new NoRecord("Pleaze insert the Patient Id!");
		if(medicalRecord.getDoctor() ==  null || medicalRecord.getDoctor().getDoctorId() ==0) throw new NoRecord("Pleaze insert the Doctor Id!");
		
		List<Appointment> appointments = apppointRepository.findByPatient(medicalRecord.getPatient().getPatientId());
		for (Appointment appointment : appointments) {
			
			if (appointment.getStatus().equals(Status.COMPLETED)) {
				appointment.setDoctor(doctorRepository.findById(appointment.getDoctor().getDoctorId()).get());
				appointment.setPatient(patientRepository.findById(appointment.getPatient().getPatientId()).get());
				return medicalRecordRepository.save(medicalRecord);
			}
		}

		throw new NoRecord("Application is not Completed!");
	}
	
	
	// ---------------- saveAll ----------------
	public List<MedicalRecord> saveAll(List<MedicalRecord> medicalRecords) {

	    for (MedicalRecord medicalRecord : medicalRecords) {

	   
			List<Appointment> appointments = apppointRepository.findByPatient(
	                        medicalRecord.getPatient().getPatientId()
	                );

	        boolean completedFound = false;

	        for (Appointment appointment : appointments) {
	            if (appointment.getStatus() == Status.COMPLETED) {
	                completedFound = true;
	                break;
	            }
	        }

	        if (!completedFound) {
	            throw new NoRecord(
	                "Appointment is not completed for patient id : "
	                + medicalRecord.getPatient().getPatientId()
	            );
	        }
	    }

	    return medicalRecordRepository.saveAll(medicalRecords);
	}


	// -----------------fetchAll------------------
	public List<MedicalRecord> fetchAll() {
		List<MedicalRecord> list = medicalRecordRepository.findAll();
		if (!list.isEmpty()) {
			return list;
		} else {
			throw new NoRecord("No Record in DataBase!");
		}
	}

	// -----------------fetchById----------------
	public MedicalRecord fetchById(Integer id) {
		Optional<MedicalRecord> opt = medicalRecordRepository.findById(id);
		if (opt.isPresent()) {
			return opt.get();
		} else {
			throw new NoRecord(id + " Id is Not Found!");
		}
	}

	// ----------------fetchByDoctor------------
	public List<MedicalRecord> fetchByDoctor(Integer id) {
		List<MedicalRecord> opt = medicalRecordRepository.findByDoctor(id);
		if (!opt.isEmpty()) {
			return opt;
		} else {
			throw new NoRecord(id + " Id is Not Found!");
		}
	}

	// ----------------fetchByDoctor------------
	public List<MedicalRecord> fetchByPatient(Integer id) {
		List<MedicalRecord> opt = medicalRecordRepository.findByPatient(id);
		if (!opt.isEmpty()) {
			return opt;
		} else {
			throw new NoRecord(id + " Id is Not Found!");
		}
	}
	
	//----------------fetchByAppointment---------------
	public List<MedicalRecord> fetchByAppointment(Integer id) {
		List<MedicalRecord> opt = medicalRecordRepository.findByAppointment(id);
		if (!opt.isEmpty()) {
			return opt;
		} else {
			throw new NoRecord(id + " Id is Not Found!");
		}
	}
	
	//--------------fetchByVisitDate----------------------
	public List<MedicalRecord> fetchByVisitDate(LocalDate date) {
		List<MedicalRecord> opt = medicalRecordRepository.findByVisitDate(date);
		if (!opt.isEmpty()) {
			return opt;
		} else {
			throw new NoRecord(date + " this date Not Visiter!");
		}
	}
	
	

}
