package com.Kunal.s.project.hospital.management.repository;

import com.Kunal.s.project.hospital.management.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}