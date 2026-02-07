package com.mx.ExamenSemana3.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="EMPLOYEE_WORKED_HOURS")
public class EmployeeWorkedHours {
	@Id
	@Column(name="ID")
	@JsonProperty(access=Access.WRITE_ONLY)
	private Integer id;
	@Column(name="EMPLOYEE_ID")
	private Integer employeeId;
	
	@Column(name="WORKED_HOURS")
	private Integer workedHours;
	
	@Column(name="WORKED_DATE")
	private LocalDate workedDate;
	
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="EMPLOYEE_ID", insertable=false, updatable=false)
	private Employees employee;
}
