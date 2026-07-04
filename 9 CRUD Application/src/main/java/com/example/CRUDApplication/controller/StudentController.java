package com.example.CRUDApplication.controller;

import com.example.CRUDApplication.entity.Student;
import com.example.CRUDApplication.service.StudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public Student createStudent(@RequestBody Student student){
        System.out.println("Inside Student Controller");
        Student createdStudent = studentService.createStudent(student);
        System.out.println("Exiting Student Controller");
        return createdStudent;
    }
    /*
     * This method is triggered whenever a POST request is made to /api/students/create.
     *
     * The @RequestBody annotation tells Spring to take the incoming JSON data
     * from the request and convert it into a Student object.
     *
     * Internally, Jackson (Spring's JSON library) creates a new Student object
     * and uses its setters (setName, setAge, etc.) to fill in the values
     * from the JSON keys — this process is called deserialization.
     *
     * By the time the method body runs, the 'student' object is already
     * fully populated and ready to use.
     *
     * Getters (like getName()) are not used here; they come into play later,
     * when we need to read data out of the object or send it back as a
     * JSON response (serialization).
     */
}
