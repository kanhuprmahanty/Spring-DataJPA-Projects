package com.kpm.caching.controller;
import com.kpm.caching.entity.Employee; import com.kpm.caching.service.EmployeeService; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/employees") public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @GetMapping public List<Employee> all(){return service.all();} @GetMapping("/{id}") public Employee find(@PathVariable Long id){return service.find(id);}
 @PostMapping public Employee save(@RequestBody Employee e){return service.save(e);} @DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}
