package com.mx.ExamenSemana3.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.ExamenSemana3.entity.EmployeeWorkedHours;

public interface WorkingHoursRepository extends JpaRepository<EmployeeWorkedHours, Integer> {

}
