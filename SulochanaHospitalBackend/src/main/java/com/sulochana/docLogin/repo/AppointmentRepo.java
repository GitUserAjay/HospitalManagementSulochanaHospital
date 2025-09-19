package com.sulochana.docLogin.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sulochana.docLogin.entity.Appointment;

public interface AppointmentRepo extends JpaRepository<Appointment, Long> {

}
