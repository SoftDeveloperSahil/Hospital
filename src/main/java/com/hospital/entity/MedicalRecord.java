package com.hospital.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class MedicalRecord {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int recordId;
	private String diagnosis;
	private String treatment;
	private LocalDate date;

	@OneToOne(mappedBy = "medicalRecord")
	@JsonIgnore
	private Prescription perscription;

	@ManyToOne
	@JoinColumn(name = "doctor_Id")
	private Doctor doctor;

	@ManyToOne
	@JoinColumn(name = "patient_Id")
	private Patient patient;
}
