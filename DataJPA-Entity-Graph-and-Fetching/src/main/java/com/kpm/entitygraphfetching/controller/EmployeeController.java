package com.kpm.entitygraphfetching.controller;
import com.kpm.entitygraphfetching.entity.Employee; import com.kpm.entitygraphfetching.service.EmployeeService; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/employees") public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @GetMapping public List<Employee> all(){return service.all();} @PostMapping public Employee save(@RequestBody Employee e){return service.save(e);}
}
