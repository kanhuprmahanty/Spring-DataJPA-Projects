package com.kpm.dynamicqueries.controller;
import com.kpm.dynamicqueries.entity.Employee; import com.kpm.dynamicqueries.service.EmployeeService; import org.springframework.web.bind.annotation.*; import org.springframework.data.domain.Page; import java.math.BigDecimal;
@RestController @RequestMapping("/api/employees") public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @GetMapping("/search") public Page<Employee> search(@RequestParam(required=false) String department,@RequestParam(required=false) String name,@RequestParam(required=false) BigDecimal minimumSalary,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="5") int size){return service.search(department,name,minimumSalary,page,size);}
}
