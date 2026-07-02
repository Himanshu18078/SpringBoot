package com.example.CRUDOperation.repository;

import com.example.CRUDOperation.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {
    public Student saveStudent(Student studentReq){
        System.out.println("Inside Student Repository");
        System.out.println("Inside Student Repository");
        Student s1 = new Student();
        s1.setName("Himanshu");
        s1.setAge(21);
        s1.setEmail("himanshubisht762@gmail.com");
        s1.setRollNo(18078);
        s1.setSubjects("Spring Boot");
        return s1;

    }
}
