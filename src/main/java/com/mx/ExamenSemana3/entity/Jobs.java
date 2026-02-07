package com.mx.ExamenSemana3.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="JOBS")
public class Jobs {
	@Id
	@Column(name = "ID")
	private Integer id;
	
	@Column(name="NAME")
	private String name;
	
	@Column(name="SALARY")
	private Double salary;
	
	@OneToMany(mappedBy="jobId",cascade= CascadeType.ALL)
	@JsonIgnore
	private List<Employees> lista = new ArrayList<>();
	
}
