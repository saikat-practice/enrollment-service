package com.academy.enrollment_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.academy.enrollment_service.entity.Student;

public interface StudentRepository 
    extends JpaRepository<Student, Long> {
        public Boolean existsByEmail(String email);

}
