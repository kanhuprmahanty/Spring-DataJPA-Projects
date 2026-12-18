package com.kpm.dynamicqueries.service;
import com.kpm.dynamicqueries.entity.Employee; import com.kpm.dynamicqueries.repository.*; import org.springframework.stereotype.Service; import org.springframework.data.domain.*; import java.math.BigDecimal;
@Service public class EmployeeService {
 private final EmployeeRepository repository; public EmployeeService(EmployeeRepository repository){this.repository=repository;}
 public Page<Employee> search(String department,String name,BigDecimal minimum,int page,int size){
  return repository.findAll(EmployeeSpecifications.department(department).and(EmployeeSpecifications.nameContains(name)).and(EmployeeSpecifications.minimumSalary(minimum)),PageRequest.of(page,size));
 }
}
