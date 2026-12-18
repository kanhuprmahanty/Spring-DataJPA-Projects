package com.kpm.repositoryinterfaces.repository;

import com.kpm.repositoryinterfaces.entity.Product;
import org.springframework.data.repository.ListCrudRepository;

public interface ProductRepository extends ListCrudRepository<Product, Long> {
}
