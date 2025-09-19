package com.sulochana.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.sulochana.entity.Patient;
import com.sulochana.repo.PatientRepo;

public interface PatientService {
	
	
	public Patient registerPatient(Patient p);

	public Patient getPatientById(Long id);

	public List<Patient> getAllPatients();
}
