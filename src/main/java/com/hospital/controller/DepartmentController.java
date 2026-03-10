package com.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.dto.ResponseStructure;
import com.hospital.entity.Department;
import com.hospital.service.DepartmentService;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {
	private final DepartmentService service;

	@Autowired
	public DepartmentController(DepartmentService service) {
		this.service = service;
	}

	// ----------------save--------------------
	@PostMapping
	public ResponseEntity<ResponseStructure<Department>> saveDepartment(@RequestBody Department dpt) {
		return service.saveDepartment(dpt);
	}


	  // ----------------saveAll--------------------
	  
	  @PostMapping("/all") public
	  ResponseEntity<ResponseStructure<List<Department>>> saveAllDepartment(
	  
	  @RequestBody List<Department> dptList) { return
	  service.saveAllDepartment(dptList); }
	 

	// ----------------FindAll--------------------
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Department>>> findAll() {
		return service.findAllDepartment();
	}

	// ----------------FindById--------------------
	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<Department>> findDepartmentById(@PathVariable Integer id) {
		return service.findDepartmentById(id);
	}

	// ----------------FindByDepartmentName--------------------
	@GetMapping("/departmentName/{name}")
	public ResponseEntity<ResponseStructure<Department>> findDepartmentName(@PathVariable String name) {
		return service.findByDepartmentName(name);
	}

	// ----------------update--------------------
	@PutMapping
	public ResponseEntity<ResponseStructure<Department>> updateDepartment(@RequestBody Department dpt) {
		return service.updateDepartment(dpt);
	}

	// ----------------Delete--------------------
	@DeleteMapping
	public ResponseEntity<ResponseStructure<String>> deleteDepartment(@RequestBody Department dpt) {
		return service.deleteDepartment(dpt);
	}

}
