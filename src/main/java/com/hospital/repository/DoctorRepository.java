package com.hospital.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hospital.entity.Doctor;

public interface DoctorRepository  extends JpaRepository<Doctor, Integer> {

	List<Doctor> findBySpecialization(String specialization);

	
	
	@Query("select d from Doctor d join d.appointments a join a.patient p where p.id=?1")
	List<Doctor> findByPatient(Integer id);

	@Query("select d from Doctor d where d.department.departmentId=?1")
	List<Doctor> findByDepartment(Integer id);


	@Query("select d from Doctor d join d.appointments a where a.appointmentId=?1")
	List<Doctor> findByAppointment(Integer id);
	

}
