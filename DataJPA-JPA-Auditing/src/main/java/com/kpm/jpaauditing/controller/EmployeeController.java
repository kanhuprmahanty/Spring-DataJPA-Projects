package com.kpm.jpaauditing.controller;
import com.kpm.jpaauditing.entity.Employee; import com.kpm.jpaauditing.service.EmployeeService; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/employees") public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @GetMapping public List<Employee> all(){return service.all();} @PostMapping public Employee save(@RequestBody Employee e){return service.save(e);}
}
