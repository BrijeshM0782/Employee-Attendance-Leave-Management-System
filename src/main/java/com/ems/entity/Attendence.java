package com.ems.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Attendence{
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer attendanceId;
	
	@CreationTimestamp
	private LocalDate date;
	
	@CreationTimestamp
	private LocalTime checkIn;
	
	private LocalTime checkOut;
	
	private Double workingHours;
	
	private Boolean status;
	
	@ManyToOne
	@JoinColumn(name="emp_id",nullable = false)
	private Employee employee;
	
	
}
