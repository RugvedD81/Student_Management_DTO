package com.sm.Student_Management_DTO.repository;

import com.sm.Student_Management_DTO.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
