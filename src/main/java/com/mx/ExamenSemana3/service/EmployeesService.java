package com.mx.ExamenSemana3.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.ExamenSemana3.entity.Employees;
import com.mx.ExamenSemana3.entity.Genders;
import com.mx.ExamenSemana3.entity.Jobs;
import com.mx.ExamenSemana3.repository.EmployeesRepository;
import com.mx.ExamenSemana3.repository.GendersRepository;
import com.mx.ExamenSemana3.repository.JobsRepository;

@Service
public class EmployeesService {

	
	@Autowired
	EmployeesRepository employeeRepository;
	@Autowired
	GendersRepository gendersRepository;
	@Autowired
	JobsRepository jobsRepository;
	
	@Transactional(readOnly = true)
	public List<Employees> mostrarTodosEmpleados(){
		return employeeRepository.findAll();
	}

	@Transactional
	public Employees buscarEmpleadoId(Integer idEmpleado) {
		Employees empleado = employeeRepository.findById(idEmpleado).orElse(null);
		if(empleado!=null) {
			return empleado;
		}
		return null;
	}
	
	
	@Transactional
	public String guardarEmpleado(Employees empleado) {
		String nombreEmpleado = empleado.getName().trim().replace(" ","");
		String apellidoEmpleado = empleado.getLastName().trim().replace(" ", "");
	
		Employees nombreExistente = employeeRepository.findByName(empleado.getName());
		Employees apellidoExistente = employeeRepository.findByLastName(empleado.getLastName());
		
		if(nombreExistente != null && apellidoExistente!=null) {
			if(nombreEmpleado.equalsIgnoreCase(nombreExistente.getName()) && apellidoEmpleado.equalsIgnoreCase(apellidoExistente.getLastName())) {
				return "Empleado registrado";
			}
		}
		
		
		LocalDate hoy = LocalDate.now();
		long edad = ChronoUnit.YEARS.between(empleado.getBirthdate(), hoy);
		if(edad <18) {
			return "Menor de edad";
		}
		
		Jobs jobIdEncontrado = jobsRepository.findById(empleado.getJobId()).orElse(null);
		Genders genderIdEncontrado = gendersRepository.findById(empleado.getGenderId()).orElse(null);
		
		if(jobIdEncontrado!=null) {
			if(genderIdEncontrado!=null) {
				employeeRepository.save(empleado);
				return "Empleado Registrado";
			}else {
				return "Género no existe";
			}
		}else {
			return "Id de trabajo no existe";
		}
	
	}
	
	@Transactional
	public String editarEmpleado(Employees empleado) {
		if (empleado.getId() == null || !employeeRepository.existsById(empleado.getId())) {
	        return "El empleado con ese ID no existe";
	    }
		String nombreEmpleado = empleado.getName().trim().replace(" ","");
		String apellidoEmpleado = empleado.getLastName().trim().replace(" ", "");
		
		LocalDate hoy = LocalDate.now();
		long edad = ChronoUnit.YEARS.between(empleado.getBirthdate(), hoy);
		if(edad <18) {
			return "Menor de edad";
		}
		
		Jobs jobIdEncontrado = jobsRepository.findById(empleado.getJobId()).orElse(null);
		Genders genderIdEncontrado = gendersRepository.findById(empleado.getGenderId()).orElse(null);
		
		if(jobIdEncontrado!=null) {
			if(genderIdEncontrado!=null) {
				employeeRepository.save(empleado);
				return "Empleado Registrado";
			}else {
				return "Género no existe";
			}
		}else {
			return "Id de trabajo no existe";
		}
	}
	
	@Transactional
	public boolean eliminarEmpleado(Integer idEmpleado) {
		Employees empleadoEliminar = buscarEmpleadoId(idEmpleado);
		if(empleadoEliminar!=null) {
			employeeRepository.deleteById(idEmpleado);
			return true;
		}
		return false;
	}
}
