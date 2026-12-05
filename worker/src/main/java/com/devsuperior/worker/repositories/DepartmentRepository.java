package com.devsuperior.worker.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devsuperior.worker.entities.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long>{

}
