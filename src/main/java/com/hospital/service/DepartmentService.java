package com.hospital.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hospital.dao.DepartmentDao;
import com.hospital.dto.ResponseStructure;
import com.hospital.entity.Department;

@Service
public class DepartmentService {

	private final DepartmentDao dao;

	@Autowired
	public DepartmentService(DepartmentDao dao) {
		this.dao = dao;
	}

	// ----------------Save-------------------
	public ResponseEntity<ResponseStructure<Department>> saveDepartment(Department dpt) {
		ResponseStructure<Department> structure = new ResponseStructure<Department>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Department Save In DataBase!");
		structure.setData(dao.saveDepartment(dpt));

		return new ResponseEntity<ResponseStructure<Department>>(structure, HttpStatus.CREATED);
	}

	// ----------------Save All-------------------
	public ResponseEntity<ResponseStructure<List<Department>>> saveAllDepartment(List<Department> dpt) {
		ResponseStructure<List<Department>> structure = new ResponseStructure<List<Department>>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("Department Save In DataBase!");
		structure.setData(dao.saveAllDepartment(dpt));

		return new ResponseEntity<ResponseStructure<List<Department>>>(structure, HttpStatus.CREATED);
	}

	// ----------------FindAll-------------------
	public ResponseEntity<ResponseStructure<List<Department>>> findAllDepartment() {
		ResponseStructure<List<Department>> structure = new ResponseStructure<List<Department>>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("All Records In DataBase!");
		structure.setData(dao.fetchAll());

		return new ResponseEntity<ResponseStructure<List<Department>>>(structure, HttpStatus.OK);
	}

	// ----------------FindById-------------------
	public ResponseEntity<ResponseStructure<Department>> findDepartmentById(Integer id) {
		ResponseStructure<Department> structure = new ResponseStructure<Department>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Id Record In DataBase by id !");
		structure.setData(dao.fetchById(id));

		return new ResponseEntity<ResponseStructure<Department>>(structure, HttpStatus.OK);
	}

	// ----------------Update-------------------
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(Department dpt) {
		ResponseStructure<Department> structure = new ResponseStructure<Department>();
		structure.setStatusCode(HttpStatus.CREATED.value());
		structure.setMessage("update Record In DataBase!");
		structure.setData(dao.updateDepartment(dpt));

		return new ResponseEntity<ResponseStructure<Department>>(structure, HttpStatus.CREATED);
	}

	// ----------------Delete-------------------
	public ResponseEntity<ResponseStructure<String>> deleteDepartment(Department dpt) {
		ResponseStructure<String> structure = new ResponseStructure<String>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Delete Record In DataBase!");
		structure.setData(dao.deleteDepartment(dpt));

		return new ResponseEntity<ResponseStructure<String>>(structure, HttpStatus.OK);
	}

	// ----------------FindByName-------------------
	public ResponseEntity<ResponseStructure<Department>> findByDepartmentName(String name) {
		ResponseStructure<Department> structure = new ResponseStructure<Department>();
		structure.setStatusCode(HttpStatus.OK.value());
		structure.setMessage("Name Record In DataBase By DepartmentName!");
		structure.setData(dao.fetchByDepartmentName(name));

		return new ResponseEntity<ResponseStructure<Department>>(structure, HttpStatus.OK);
	}

}
