package com.kpm.repositoryinterfaces.repository;

import com.kpm.repositoryinterfaces.entity.Course;
import org.springframework.data.repository.CrudRepository;

/**
 * Separate write repository because PagingAndSortingRepository focuses
 * on paging and sorting and does not itself declare CRUD methods.
 */
public interface CourseCommandRepository extends CrudRepository<Course, Long> {
}
