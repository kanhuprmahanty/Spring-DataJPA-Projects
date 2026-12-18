package com.kpm.jpaauditing.service;
import com.kpm.jpaauditing.entity.Employee; import com.kpm.jpaauditing.repository.EmployeeRepository; import org.springframework.stereotype.Service; import java.util.List;
@Service public class EmployeeService {
 private final EmployeeRepository repository; public EmployeeService(EmployeeRepository repository){this.repository=repository;}
 public List<Employee> all(){return repository.findAll();} public Employee save(Employee e){return repository.save(e);}
}
