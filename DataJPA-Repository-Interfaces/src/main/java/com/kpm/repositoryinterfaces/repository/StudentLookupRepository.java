package com.kpm.repositoryinterfaces.repository;

import com.kpm.repositoryinterfaces.entity.Student;
import org.springframework.data.repository.Repository;
import java.util.List;
import java.util.Optional;

/**
 * Demonstrates the minimal Repository marker abstraction:
 * only explicitly declared methods are exposed.
 * This interface is intentionally not injected into the demo controller,
 * because StudentRepository already provides the full JpaRepository API.
 */
public interface StudentLookupRepository extends Repository<Student, Long> {
    Optional<Student> findById(Long id);
    List<Student> findAllByNameContainingIgnoreCase(String name);
}
