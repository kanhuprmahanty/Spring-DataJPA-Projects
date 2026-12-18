package com.kpm.repositoryinterfaces.repository;

import com.kpm.repositoryinterfaces.entity.Book;
import org.springframework.data.repository.CrudRepository;

public interface BookRepository extends CrudRepository<Book, Long> {
}
