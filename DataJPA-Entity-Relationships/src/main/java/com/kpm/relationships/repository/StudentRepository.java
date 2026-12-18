package com.kpm.relationships.repository;

import com.kpm.relationships.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {}
