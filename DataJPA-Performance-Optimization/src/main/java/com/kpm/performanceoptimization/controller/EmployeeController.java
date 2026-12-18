package com.kpm.performanceoptimization.controller;
import com.kpm.performanceoptimization.entity.Employee; import com.kpm.performanceoptimization.service.EmployeeService; import com.kpm.performanceoptimization.dto.EmployeeSummary; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/employees") public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @GetMapping public List<Employee> all(){return service.all();} @GetMapping("/with-department") public List<Employee> withDepartment(){return service.withDepartment();}
 @GetMapping("/summary") public List<EmployeeSummary> summaries(){return service.summaries();}
}
