package com.kpm.paginationsorting.service;
import com.kpm.paginationsorting.entity.Employee;
import com.kpm.paginationsorting.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import java.util.List;
@Service public class EmployeeService {
 private final EmployeeRepository repository;
 public EmployeeService(EmployeeRepository repository){this.repository=repository;}
 public Page<Employee> page(int page,int size){return repository.findAll(PageRequest.of(page,size,Sort.by("name").ascending()));}
 public List<Employee> sort(String field,boolean asc){return repository.findAll(asc?Sort.by(field).ascending():Sort.by(field).descending());}
}
