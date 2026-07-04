package com.example.CRUDApplication.service;

import com.example.CRUDApplication.entity.Student;
import com.example.CRUDApplication.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq){
        //Business Logic
        System.out.println("Inside Student Service");
         Student studentResp = studentRepository.saveStudent(studentReq);
        System.out.println("Exiting Student Service");

        return studentResp;
    }
}
