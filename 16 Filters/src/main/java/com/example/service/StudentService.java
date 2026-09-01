package com.example.service;

import com.example.entity.Student;
import com.example.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }


    public Student createStudent(Student student){
        Optional<Student> optionalStudent = studentRepository.findById(student.getId());
        optionalStudent.orElseThrow(() ->
                new IllegalArgumentException("Student already exists")
        );
        return studentRepository.save(student);
    }
}
