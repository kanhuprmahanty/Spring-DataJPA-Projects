package com.kpm.repositoryinterfaces.repository;

import com.kpm.repositoryinterfaces.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentSearchRepositoryImpl implements StudentSearchRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Student> searchByName(String name) {
        return entityManager.createQuery(
                "select s from Student s where lower(s.name) like lower(:name)",
                Student.class)
            .setParameter("name", "%" + name + "%")
            .getResultList();
    }
}
