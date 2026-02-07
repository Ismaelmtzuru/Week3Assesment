package com.mx.ExamenSemana3.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ExamenSemana3.entity.EmployeeWorkedHours;
import com.mx.ExamenSemana3.entity.Employees;
import com.mx.ExamenSemana3.repository.EmployeesRepository;
import com.mx.ExamenSemana3.repository.WorkingHoursRepository;

@Service
public class EmployeeWorkingHoursService {
	
	@Autowired
	EmployeesRepository employeeRepository;
	
	@Autowired
	WorkingHoursRepository workingHourRepository;
	
	@Transactional(readOnly = true)
	public List<EmployeeWorkedHours> mostrarWorkedHours(){
		return workingHourRepository.findAll();
	}
	
	@Transactional(readOnly = true)
	public EmployeeWorkedHours buscarWorkedId(EmployeeWorkedHours employeeWorked) {
		EmployeeWorkedHours buscado = workingHourRepository.findById(employeeWorked.getId()).orElse(null);
		if (buscado !=null) {
			return buscado;
		}
		return null;
	}
	
	@Transactional
	public String guardarWorkedHours(EmployeeWorkedHours employeeWorked) {
		Integer empleadoIdWorked = employeeWorked.getEmployeeId();
		Employees buscarIdEmployees = employeeRepository.findById(empleadoIdWorked).orElse(null);
		if(buscarIdEmployees!=null) {
			if(empleadoIdWorked.equals(buscarIdEmployees.getId())) {
				workingHourRepository.save(employeeWorked);
				return "Registro añadido";
			}
		}
			
		return "ID no registrado";
	}
	
	@Transactional
	public boolean editarWorkedHours(EmployeeWorkedHours employeeWorked) {
		EmployeeWorkedHours registro = workingHourRepository.findById(employeeWorked.getId()).orElse(null);
		if(registro!=null) {
			workingHourRepository.save(employeeWorked);
			return true;
		}
		return false;
	}
	
	
	@Transactional
	public boolean eliminarWorkedHours(EmployeeWorkedHours employeeWorked) {
		EmployeeWorkedHours registro = workingHourRepository.findById(employeeWorked.getId()).orElse(null);
		if(registro!=null) {
			workingHourRepository.deleteById(employeeWorked.getId());
			return true;
		}
		return false;
	}
	
	
	
}
