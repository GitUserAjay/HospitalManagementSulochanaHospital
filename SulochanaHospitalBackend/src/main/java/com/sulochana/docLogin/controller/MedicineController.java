package com.sulochana.docLogin.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sulochana.docLogin.entity.Medicine;
import com.sulochana.docLogin.repo.MedicineRepo;

@RestController
@RequestMapping("/api/doctor")
public class MedicineController {
	
	@Autowired MedicineRepo repo;

	@PostMapping("/registerMedicine")
	public Medicine register(@RequestBody Medicine med) {
		Medicine medicine=repo.save(med);
		return medicine;
	}
	
	@GetMapping("/getMedicine/{id}")
	public Medicine getMedicine(@PathVariable Long id) {
		Optional<Medicine> opt=repo.findById(id);
		return opt.get();
	}

	
}
