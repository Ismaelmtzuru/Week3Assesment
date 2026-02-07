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

import com.mx.ExamenSemana3.entity.EmployeeWorkedHours;
import com.mx.ExamenSemana3.service.EmployeeWorkingHoursService;

@RestController
@RequestMapping(path="v1/workedHours")
public class EmployeeWorkedHoursController {
	@Autowired
	EmployeeWorkingHoursService workedService;

	@GetMapping(path="ver")
	public ResponseEntity<?> verWorkedHours(){
		List<EmployeeWorkedHours> lista = workedService.mostrarWorkedHours();
		if(lista.size()>0) {
			return new ResponseEntity<List<EmployeeWorkedHours>>(lista,HttpStatus.CREATED);
		}else {
			return new ResponseEntity<String>("No hay registros para mostrar",HttpStatus.OK);
		}
	}
	
	
	@PostMapping(path="guardar")
	public ResponseEntity<?> guardarWorkedHours(@RequestBody EmployeeWorkedHours employeeWorked){
		try {
			String response = workedService.guardarWorkedHours(employeeWorked);
			if(response.equals("Registro añadido")){
				return new ResponseEntity<EmployeeWorkedHours>(employeeWorked,HttpStatus.CREATED);
			}else {
				return new ResponseEntity<String>("ID empleado no está registrado",HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return new ResponseEntity<String>("Error en el sistema: " + e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	@PutMapping(path="editar")
	public ResponseEntity<String> editarWorkedHours(@RequestBody EmployeeWorkedHours employeeWorked){
		try {
			boolean registro = workedService.editarWorkedHours(employeeWorked);
			if (registro==true) {
				return new ResponseEntity<String>("Registro Editado",HttpStatus.CREATED);
			}else {
				return new ResponseEntity<String>("No se encuentra ID para editar",HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return new ResponseEntity<String>("Error del sistema: " + e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	
	@PostMapping(path="eliminar")
	public ResponseEntity<?> eliminarWorkedhours(@RequestBody EmployeeWorkedHours employeeWorked){
		try {
			boolean registro = workedService.eliminarWorkedHours(employeeWorked);
			if(registro ==true) {
				return new ResponseEntity<String>("Registro eliminado",HttpStatus.CREATED);
			}else {
				return new ResponseEntity<String>("No existe ID para eliminar registro",HttpStatus.BAD_REQUEST);
			}
		}catch(Exception e) {
			return new ResponseEntity<String>("Error interno: " +e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping(path="buscarIndividual")
	public ResponseEntity<?> buscarIndividual(@RequestBody EmployeeWorkedHours employeeWorked){
		EmployeeWorkedHours registro = workedService.buscarWorkedId(employeeWorked);
		if( registro !=null) {
			return new ResponseEntity<EmployeeWorkedHours>(registro,HttpStatus.CREATED);
		}else {
			return new ResponseEntity<String>("No existe ID",HttpStatus.BAD_REQUEST);
		}
	}
	
	
}
