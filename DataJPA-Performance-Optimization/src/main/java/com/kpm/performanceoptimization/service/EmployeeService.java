package com.kpm.performanceoptimization.service;
import com.kpm.performanceoptimization.entity.Employee; import com.kpm.performanceoptimization.repository.EmployeeRepository; import com.kpm.performanceoptimization.dto.EmployeeSummary; import org.springframework.stereotype.Service; import java.util.List;
@Service public class EmployeeService {
 private final EmployeeRepository repository; public EmployeeService(EmployeeRepository repository){this.repository=repository;}
 public List<Employee> all(){return repository.findAll();} public List<Employee> withDepartment(){return repository.findAllWithDepartment();} public List<EmployeeSummary> summaries(){return repository.findAllSummaries();}
}
