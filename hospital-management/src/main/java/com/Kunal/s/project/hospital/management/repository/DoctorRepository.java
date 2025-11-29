package com.Kunal.s.project.hospital.management.repository;

import com.Kunal.s.project.hospital.management.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}