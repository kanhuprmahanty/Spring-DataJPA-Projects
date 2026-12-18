package com.kpm.locking.service;
import com.kpm.locking.entity.Employee; import com.kpm.locking.repository.EmployeeRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.math.BigDecimal;
@Service public class EmployeeService {
 private final EmployeeRepository repository; public EmployeeService(EmployeeRepository repository){this.repository=repository;}
 public Employee find(Long id){return repository.findById(id).orElseThrow();}
 @Transactional public Employee updateSalary(Long id,BigDecimal amount){Employee e=repository.findById(id).orElseThrow();e.setSalary(amount);return repository.save(e);}
}
