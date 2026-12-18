package com.kpm.repositoryinterfaces.repository;

import com.kpm.repositoryinterfaces.entity.Course;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface CourseRepository extends PagingAndSortingRepository<Course, Long> {
}
