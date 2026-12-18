package com.kpm.repositoryinterfaces.repository;

import com.kpm.repositoryinterfaces.entity.Student;
import java.util.List;

public interface StudentSearchRepository {
    List<Student> searchByName(String name);
}
