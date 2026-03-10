package com.hospital.entity;



import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hospital.dto.Gender;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Patient {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int patientId;
	private String patientName;
	private int age;
	@Enumerated(EnumType.STRING)
	private Gender gender;
	@Column(unique = true)
	private long phone;
	@Column(unique = true)
	private String email;

	
	@OneToMany(mappedBy = "patient",cascade = CascadeType.ALL)
	@JsonIgnore
	private List<Appointment>  appointments;
	
	
	@OneToMany(mappedBy = "patient",cascade = CascadeType.ALL)
	@JsonIgnore
	private List<MedicalRecord> medicalRecords;
}
