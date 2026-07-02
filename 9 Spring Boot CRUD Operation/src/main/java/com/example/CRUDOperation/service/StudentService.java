package com.example.CRUDOperation.service;

import com.example.CRUDOperation.entity.Student;
import com.example.CRUDOperation.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createService(Student studentReq){
        System.out.println("Inside Student Service");
       Student studentResp =  studentRepository.saveStudent(studentReq);
        System.out.println("Inside Student Service");
       return studentResp;
    }
}
