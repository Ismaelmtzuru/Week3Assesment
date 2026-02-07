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
@Table(name="GENDERS")
public class Genders {
	@Id
	@Column(name="ID")
	private Integer id;
	
	
	@Column(name="NAME")
	private String name;
	
	@OneToMany(mappedBy="genderId",cascade= CascadeType.ALL)
	@JsonIgnore
	private List<Employees> lista = new ArrayList<>();
}
