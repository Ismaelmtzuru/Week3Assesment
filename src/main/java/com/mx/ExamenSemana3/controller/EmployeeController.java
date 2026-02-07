package com.mx.ExamenSemana3.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.ExamenSemana3.entity.Employees;
import com.mx.ExamenSemana3.service.EmployeesService;

@RestController
@RequestMapping(path = "v1/employees")
public class EmployeeController {

	@Autowired
	EmployeesService employeeService;

	@GetMapping(path = "todosEmpleados")
	public ResponseEntity<?> mostrarEmpleados() {
		List<Employees> lista = employeeService.mostrarTodosEmpleados();
		if (lista.size() > 0) {
			return new ResponseEntity<List<Employees>>(lista, HttpStatus.CREATED);
		} else {
			return new ResponseEntity<String>("No hay registros en la base de datos", HttpStatus.OK);
		}
	}

	@PostMapping(path = "buscarEmpleado")
	public ResponseEntity<?> buscarEmpleadoId(@RequestBody Employees employee) {
		Employees empleadoBuscado = employeeService.buscarEmpleadoId(employee.getId());
		if (empleadoBuscado != null) {
			return new ResponseEntity<Employees>(empleadoBuscado, HttpStatus.CREATED);
		} else {
			return new ResponseEntity<String>("No existe empleado con ese ID", HttpStatus.OK);
		}
	}

	@PostMapping(path = "guardarEmpleado")
	public ResponseEntity<?> registrarEmpleado(@RequestBody Employees employee) {
		try {
			String response = employeeService.guardarEmpleado(employee);
			if (response.equals("Empleado registrado")) {
				return new ResponseEntity<String>("El nombre ya está registrado", HttpStatus.OK);
			} else if (response.equals("Menor de edad")) {
				return new ResponseEntity<String>("El usuario debe ser mayor de edad", HttpStatus.BAD_REQUEST);
			}else if(response.equals("Género no existe")) {
				return new ResponseEntity<String>("El género no existe en los registros", HttpStatus.BAD_REQUEST);
			}else if(response.equals("Id de trabajo no existe")) {
				return new ResponseEntity<String>("El ID del trabajo indicado no existe en los registros.",HttpStatus.BAD_REQUEST);
			}else {
				return new ResponseEntity<Employees>(employee, HttpStatus.CREATED);
			}
		} catch (Exception e) {
			return new ResponseEntity<String>("Error interto: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PutMapping(path="editarEmpleado")
	public ResponseEntity<?> editarEmpleado(@RequestBody Employees employee){
		try {
			String response = employeeService.guardarEmpleado(employee);
			if (response.equals("El empleado con ese ID no existe")) {
				return new ResponseEntity<String>("El nombre no está registrado", HttpStatus.NOT_FOUND);
			} else if (response.equals("Menor de edad")) {
				return new ResponseEntity<String>("El usuario debe ser mayor de edad", HttpStatus.BAD_REQUEST);
			}else if(response.equals("Género no existe")) {
				return new ResponseEntity<String>("El género no existe en los registros", HttpStatus.BAD_REQUEST);
			}else if(response.equals("Id de trabajo no existe")) {
				return new ResponseEntity<String>("El ID del trabajo indicado no existe en los registros.",HttpStatus.BAD_REQUEST);
			}else {
				return new ResponseEntity<Employees>(employee, HttpStatus.CREATED);
			}
		} catch (Exception e) {
			return new ResponseEntity<String>("Error interto: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping(path="eliminarEmpleado")
	public ResponseEntity<?> eliminarEmpleado(@RequestBody Employees employee){
		boolean response = employeeService.eliminarEmpleado(employee.getId());
		if(response == true) {
			return new ResponseEntity<String>("Empleado eliminado",HttpStatus.OK);
		}else {
			return new ResponseEntity<String>("No existe empleado con ese ID",HttpStatus.OK);
		}
	}
	
}









