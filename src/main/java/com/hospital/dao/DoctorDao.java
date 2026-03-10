package com.hospital.dao;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hospital.entity.Department;
import com.hospital.entity.Doctor;
import com.hospital.exception_handler.NoRecord;
import com.hospital.repository.DepartmentRepository;
import com.hospital.repository.DoctorRepository;

@Repository
public class DoctorDao {

	private final DoctorRepository doctorRepository;
	
	private final DepartmentRepository departmentRepository;

	@Autowired
	public DoctorDao(DoctorRepository doctorRepository, DepartmentRepository departmentRepository) {
		this.doctorRepository = doctorRepository;
		this.departmentRepository = departmentRepository;
	}



	// -------------save---------------------
	public Doctor saveDoctor(Doctor doctor) {
		if(doctor.getDepartment() == null || doctor.getDepartment().getDepartmentId()==0)  throw new NoRecord("Department id is  Mandartory!");
		
		Optional<Department> opt = departmentRepository.findById(doctor.getDepartment().getDepartmentId());
		if(opt!=null){
			doctor.setDepartment(opt.get());
			return doctorRepository.save(doctor);
		}
		else {
			 throw new NoRecord("Department Not Found!");
		}
	}

	// -------------saveAll---------------------
	public List<Doctor> saveAllDoctor(List<Doctor> drList) {
		if (drList.size() > 0) {
			return doctorRepository.saveAll(drList);
		} else {
			throw new NoRecord("Please insert the data");
		}
	}

	// -------------FindAll---------------------
	public List<Doctor> fetchAll() {
		List<Doctor> drList = doctorRepository.findAll();

		if (drList.size() > 0) {
			return drList;
		} else {
			throw new NoRecord("No Recorde in DataBase!");
		}
	}

	// -------------findById---------------------
	public Doctor fetchById(Integer id) {
		Optional<Doctor> drOpt = doctorRepository.findById(id);

		if (drOpt.isPresent()) {
			return drOpt.get();
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// -------------fetchBySpecialization---------------------
	public List<Doctor> fetchBySpecialization(String specialization) {
		List<Doctor> drOpt = doctorRepository.findBySpecialization(specialization);

		if (!drOpt.isEmpty()) {
			return drOpt;
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// ???-------------findDoctorInADepartment---------------------
	public List<Doctor> findDoctorInADepartment(Integer id) {
		List<Doctor> drOpt = doctorRepository.findByDepartment(id);

		if (!drOpt.isEmpty()) {
			return drOpt;
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// ???-------------findDoctorByPatient---------------------
	public List<Doctor> findDoctorByPatient(Integer id) {
		List<Doctor> drList = doctorRepository.findByPatient(id);

		if (!drList.isEmpty()) {
			return drList;
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// ???-------------findDoctorByAppointment---------------------
	public List<Doctor> findDoctorByAppointment(Integer id) {
		List<Doctor> drList = doctorRepository.findByAppointment(id);

		if (!drList.isEmpty()) {
			return drList;
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// ???-------------findDoctorByavalibleDay---------------------
	public List<Doctor> findDoctorByAvalable(List<String> day) {
		List<Doctor> drList = doctorRepository.findAll();
		List<Doctor> drList2 = drList.stream().filter(i-> i.getAvailableDay().containsAll(day)).collect(Collectors.toList());
		if (!drList2.isEmpty()) {
			return drList2;
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// -------------UpdateByDepartment---------------------
	public Doctor updateDoctor(Doctor dr) {
		if (dr.getDoctorId() == 0) {
			throw new NoRecord("Id is is Mandatory");
		}
		Optional<Doctor> dptOpt = doctorRepository.findById(dr.getDoctorId());

		if (dptOpt.isPresent()) {
			return doctorRepository.save(dr);
		} else {
			throw new NoRecord("Id is Not Found");
		}
	}

	// -------------Delete---------------------
	public String deleteDoctor(Doctor dpt) {
		doctorRepository.delete(dpt);
		return "Successfully";
	}

}
