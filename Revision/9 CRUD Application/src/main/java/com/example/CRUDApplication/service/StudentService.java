package com.example.CRUDApplication.service;

import com.example.CRUDApplication.dto.UpdateStudent;
import com.example.CRUDApplication.entity.Student;
import com.example.CRUDApplication.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
    }

    public List<Student> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        if (students.isEmpty()) {
            throw new IllegalArgumentException("No students found in database");
        }
        return students;
    }

    public Student updateStudent(UpdateStudent updateStudent, Long id) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));

        existingStudent.setName(updateStudent.getName());
        existingStudent.setAge(updateStudent.getAge());
        existingStudent.setEmail(updateStudent.getEmail());

        return studentRepository.save(existingStudent);
    }

    public String deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));

        studentRepository.delete(student);
        return "Student deleted successfully";
    }

    public String deleteAllStudents() {
        long count = studentRepository.count();
        if (count == 0) {
            throw new IllegalArgumentException("No students found in database");
        }

        studentRepository.deleteAll();
        return count + " students deleted successfully";
    }
}