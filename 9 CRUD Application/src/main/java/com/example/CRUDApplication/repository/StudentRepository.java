package com.example.CRUDApplication.repository;

import com.example.CRUDApplication.entity.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {
    public Student saveStudent(Student studentReq){
        //Save to db
        System.out.println("Inside Student Repository");
        System.out.println("Exiting Student Repository");
        Student s1 = new Student();
        s1.setId(1L);
        s1.setName("Himanshu");
        s1.setAge(21);
        s1.setEmail("himanshubisht762gmail.com");
        s1.setRollNo(18078);
        s1.setSubject("Spring Boot");
        return s1;
    }
}
