package com.hospital.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hospital.entity.Department;
import com.hospital.exception_handler.NoRecord;
import com.hospital.repository.DepartmentRepository;

@Repository
public class DepartmentDao {
	
	private final DepartmentRepository departmentRepository;
	
	@Autowired
	public DepartmentDao(DepartmentRepository departmentRepository) {
		this.departmentRepository = departmentRepository;
	}
	
	
	//-------------save---------------------
	public Department  saveDepartment(Department department) {
		boolean persent = departmentRepository.existsByDepartmentName(department.getDepartmentName());
		if(!persent) {
		return departmentRepository.save(department);
		}
		else {
			throw new NoRecord("Department is persent!");
		}
	}
	
	//-------------saveAll---------------------
	public List<Department>  saveAllDepartment(List<Department> dptList){
		if(dptList.size()>0) {
			return departmentRepository.saveAll(dptList);
		}
		else {
			throw new NoRecord("Please insert the data");
		}
	}
	
	//-------------FindAll---------------------
	public List<Department> fetchAll(){
		List<Department> dptList = departmentRepository.findAll();
		
		if(dptList.size()>0) {
			return dptList;
		}
		else {
			throw new NoRecord("No Recorde in DataBase!");
		}
	}
	
	
	//-------------findById---------------------
	public Department fetchById(Integer id){
		Optional<Department> dptOpt = departmentRepository.findById(id);
		
		if(dptOpt.isPresent()) {
			return dptOpt.get();
		}
		else {
			throw new NoRecord("Id is Not Found");
		}
	}
	
	//-------------UpdateByDepartment---------------------
	public Department updateDepartment(Department dpt){
		if(dpt.getDepartmentId() == 0) {
			throw new NoRecord("Id is is Mandatory");
		}
		Optional<Department> dptOpt = departmentRepository.findById(dpt.getDepartmentId());
		
		if(dptOpt.isPresent()) {
			return departmentRepository.save(dpt);
		}
		else {
			throw new NoRecord("Id is Not Found");
		}
	}
	
	//-------------Delete---------------------
	public String deleteDepartment(Department dpt) {
		departmentRepository.delete(dpt);
		return "Successfully";
	}
	
	//-------------FindByDepartmentName---------------------
	public Department fetchByDepartmentName(String dptName){
		return departmentRepository.findByDepartmentName(dptName);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
