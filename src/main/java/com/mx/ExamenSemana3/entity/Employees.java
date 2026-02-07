package com.mx.ExamenSemana3.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="EMPLOYEES")
public class Employees {
	
	@Id
	@Column(name="ID")
	private Integer id;
	
	@Column(name="JOB_ID")
	@JsonProperty(access = Access.WRITE_ONLY)
	private Integer jobId;
	
	@Column(name="GENDER_ID")
	@JsonProperty(access = Access.WRITE_ONLY)
	private Integer genderId;
	@Column(name="NAME")
	private String name;
	
	@Column(name="LAST_NAME")
	private String lastName;
	
	@Column(name="BIRTHDATE")
	private LocalDate birthdate;
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="GENDER_ID", insertable=false, updatable=false)
	private Genders gender;
	
	
	@ManyToOne(fetch=FetchType.EAGER)
	@JoinColumn(name="JOB_ID", insertable=false, updatable=false)
	private Jobs job;
	
	@OneToMany(mappedBy = "employee", cascade=CascadeType.ALL)
	@JsonIgnore
	private List<EmployeeWorkedHours> lista = new ArrayList<>();
}
