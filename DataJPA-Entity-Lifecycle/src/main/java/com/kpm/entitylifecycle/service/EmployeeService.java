package com.kpm.entitylifecycle.service;
import com.kpm.entitylifecycle.entity.Employee; import com.kpm.entitylifecycle.repository.EmployeeRepository; import org.springframework.stereotype.Service; import java.util.List;
@Service public class EmployeeService {
 private final EmployeeRepository repository; public EmployeeService(EmployeeRepository repository){this.repository=repository;}
 public List<Employee> all(){return repository.findAll();}
 public Employee save(Employee e){return repository.save(e);}
 public Employee update(Long id,String name){Employee e=repository.findById(id).orElseThrow();e.setName(name);return repository.save(e);}
 public void delete(Long id){repository.deleteById(id);}
}
