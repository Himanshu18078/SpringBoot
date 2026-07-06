package com.example.CRUDApplication.repository;

import com.example.CRUDApplication.entity.Student;
import jakarta.persistence.metamodel.SingularAttribute;
import org.springframework.data.jpa.domain.AbstractPersistable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;
//import org.springframework.stereotype.Repository;

//@Repository
// Here we don't need to add any Annotation like @Component and @Repository as we are this is an interface and we can't create an object of the interface.

public interface StudentRepository extends JpaRepository<Student , Long> {
    Optional<Student>findByIdAndDeletedIsFalse(Long id);
    List<Student>findByDeletedIsFalse();
}
