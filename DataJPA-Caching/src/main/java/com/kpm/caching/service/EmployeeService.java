package com.kpm.caching.service;
import com.kpm.caching.entity.Employee; import com.kpm.caching.repository.EmployeeRepository; import org.springframework.stereotype.Service; import org.springframework.cache.annotation.*; import java.util.List;
@Service public class EmployeeService {
 private final EmployeeRepository repository; public EmployeeService(EmployeeRepository repository){this.repository=repository;}
 @Cacheable(value="employees",key="#id") public Employee find(Long id){System.out.println("Repository lookup executed");return repository.findById(id).orElseThrow();}
 @CacheEvict(value="employees",key="#id") public void delete(Long id){repository.deleteById(id);}
 public List<Employee> all(){return repository.findAll();} public Employee save(Employee e){return repository.save(e);}
}
