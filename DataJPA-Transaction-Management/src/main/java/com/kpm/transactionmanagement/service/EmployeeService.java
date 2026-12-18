package com.kpm.transactionmanagement.service;
import com.kpm.transactionmanagement.entity.Employee; import com.kpm.transactionmanagement.repository.EmployeeRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class EmployeeService {
 private final EmployeeRepository repository; public EmployeeService(EmployeeRepository repository){this.repository=repository;}
 @Transactional public Employee create(Employee e){return repository.save(e);}
 @Transactional(readOnly=true) public List<Employee> all(){return repository.findAll();}
 @Transactional public Employee updateThenRollback(Long id,String name){Employee e=repository.findById(id).orElseThrow();e.setName(name);repository.save(e);throw new IllegalStateException("Intentional rollback demo");}
}
