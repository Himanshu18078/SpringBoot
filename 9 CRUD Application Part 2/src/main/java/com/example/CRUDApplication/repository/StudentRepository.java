package com.example.CRUDApplication.repository;

import com.example.CRUDApplication.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.stereotype.Repository;

//@Repository
// Here we don't need to add any Annotation like @Component and @Repository as we are this is an interface and we can't create an object of the interface.

public interface StudentRepository extends JpaRepository<Student , Long> {

}
