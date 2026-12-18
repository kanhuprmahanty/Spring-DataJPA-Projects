package com.kpm.repositoryinterfaces.repository;

import com.kpm.repositoryinterfaces.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository
        extends JpaRepository<Student, Long>, StudentSearchRepository {

    List<Student> findByNameContainingIgnoreCase(String name);
}
