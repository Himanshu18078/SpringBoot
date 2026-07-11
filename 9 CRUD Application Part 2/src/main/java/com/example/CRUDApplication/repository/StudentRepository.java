package com.example.CRUDApplication.repository;

import com.example.CRUDApplication.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student , Long> {
}
