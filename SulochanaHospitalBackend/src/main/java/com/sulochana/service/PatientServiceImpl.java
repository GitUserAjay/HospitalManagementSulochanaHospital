package com.sulochana.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sulochana.entity.Patient;
import com.sulochana.repo.PatientRepo;

@Service
public class PatientServiceImpl  implements PatientService{
	
	@Autowired
	PatientRepo repo;

	@Override
	public Patient registerPatient(Patient p) {
		return repo.save(p);
	}

	@Override
	public Patient getPatientById(Long id) {
		Optional<Patient> opt=repo.findById(id);
		if(opt.isEmpty()) {
			return null; //return null object and manage by contoller
		}
		else {
			return opt.get();
		}
	}

	@Override
	public List<Patient> getAllPatients() {
	
		return repo.findAll();
	}
	
	

}
