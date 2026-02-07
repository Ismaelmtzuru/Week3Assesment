package com.mx.ExamenSemana3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ExamenSemana3.entity.Employees;
import java.util.List;



public interface EmployeesRepository extends JpaRepository<Employees,Integer>{
	public Employees  findByName(String name);
	public Employees findByLastName(String lastName);

}
