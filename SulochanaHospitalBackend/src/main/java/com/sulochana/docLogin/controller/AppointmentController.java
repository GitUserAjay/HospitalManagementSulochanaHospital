package com.sulochana.docLogin.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sulochana.docLogin.entity.Appointment;
import com.sulochana.docLogin.repo.AppointmentRepo;

@RestController
@RequestMapping("/api/doctor")
@CrossOrigin(origins="http://localhost:4200")
public class AppointmentController {
	@Autowired AppointmentRepo repo;
	
	@PostMapping("/registerAppointment")
	public Appointment register(@RequestBody Appointment ap) {
		Appointment tempAp=repo.save(ap);
		return tempAp;
	}
	
	@GetMapping("/getAppointment/{id}")
	public Appointment getAppointment(@PathVariable Long id) {
		Optional<Appointment> opt=repo.findById(id);
		return opt.get();
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Appointment>> getAll(){
		return new ResponseEntity<>(repo.findAll(),HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/deleteAppointment/{id}")
	public void deleteAppointmentById(@PathVariable Long id) {
		repo.deleteById(id);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Appointment> update(@RequestBody Appointment ap){
		Appointment ap1=repo.save(ap);
		return new ResponseEntity<>(ap1,HttpStatus.ACCEPTED);
		
		
	}
	
}
