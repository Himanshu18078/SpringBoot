package com.example.CRUDApplication.controller;

import com.example.CRUDApplication.dto.UpdateStudent;
import com.example.CRUDApplication.entity.Student;
import com.example.CRUDApplication.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/student")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    //Rest api to create a student
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentService.createStudent(student));
    }
    //Rest api to get student with id
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.getStudent(id));
    }
    //Rest api to get all student
    @GetMapping("/get")
    public ResponseEntity<List<Student>> getStudent(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.getAllStudents());
    }
    //Rest api to update a student
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@Valid @RequestBody UpdateStudent updateStudent ,@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.updateStudent(updateStudent , id));
    }
    //Rest api to delete student
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.deleteStudent(id));
    }
    //Rest api to delete all student
    @DeleteMapping("/delete-all")
    public ResponseEntity<String> deleteAllStudent(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.deleteAllStudents());
    }
}
