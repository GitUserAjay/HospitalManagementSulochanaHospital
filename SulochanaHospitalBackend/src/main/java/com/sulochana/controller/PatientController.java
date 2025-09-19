package com.sulochana.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sulochana.entity.Patient;
import com.sulochana.service.PatientService;

@RestController
@RequestMapping("/api/patient")
@CrossOrigin(origins="http://localhost:4200")
public class PatientController {
	@Autowired PatientService service;
	
	@PostMapping("/register")
	public ResponseEntity<Patient> register(@RequestBody Patient p){
	  Patient p1=service.registerPatient(p);
	  System.out.println(p1);
	  return new ResponseEntity<>(p1,HttpStatus.ACCEPTED);
	 }
	
	@GetMapping("/get/{id}")
	public ResponseEntity<?> getPatient(@PathVariable Long id){
	  Patient p1=service.getPatientById(id);
	  if(p1==null) {
	  return new ResponseEntity<>("patient Not found",HttpStatus.BAD_REQUEST);
	 }
	  else {
		  return new ResponseEntity<>(p1,HttpStatus.OK); 
	  }
	}
	
	@GetMapping("/getAll")
	public List<Patient> getpatients(){
		return service.getAllPatients();
	}
	
	

}
