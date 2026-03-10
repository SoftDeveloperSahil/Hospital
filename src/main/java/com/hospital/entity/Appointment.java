package com.hospital.entity;


import java.time.LocalDateTime;

import com.hospital.dto.Status;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Appointment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int appointmentId; 
	private LocalDateTime appointmentDateTime;
	@Enumerated(EnumType.STRING)
	private Status status; 

	
	@ManyToOne
	@JoinColumn(name = "doctor_Id")
	private Doctor doctor;
	
	@ManyToOne
	@JoinColumn(name = "patient_Id")
	private Patient patient;
}


