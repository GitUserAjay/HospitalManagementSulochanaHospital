package com.sulochana.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sulochana.entity.Patient;

public interface PatientRepo extends JpaRepository<Patient,Long> {

}
