package com.sulochana.docLogin.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sulochana.docLogin.entity.Medicine;

public interface MedicineRepo extends JpaRepository<Medicine,Long> {

}
