package com.ems.entity;

import java.time.LocalDate;
import java.util.List;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Employee {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer empId;	
	
	private String empName;
	
	@Column(unique = true)
	private String mail;
	
	private String password;	
	
	private LocalDate joiningDate;
	
	private Boolean activeStatus;
	
	@OneToMany(mappedBy = "employee")
	private List<Employee> subordinates;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="manger_id")
	private Employee employee;	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="dept_id")
	private Department department;
	
	@OneToMany(mappedBy = "employee") 
	private List<Attendence> attendence;
	
	
	
	
}

