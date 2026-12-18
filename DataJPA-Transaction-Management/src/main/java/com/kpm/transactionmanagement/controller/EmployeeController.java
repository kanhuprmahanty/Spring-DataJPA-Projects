package com.kpm.transactionmanagement.controller;
import com.kpm.transactionmanagement.entity.Employee; import com.kpm.transactionmanagement.service.EmployeeService; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/employees") public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @GetMapping public List<Employee> all(){return service.all();}
 @PostMapping public Employee create(@RequestBody Employee e){return service.create(e);}
 @PutMapping("/{id}/rollback-test") public Employee rollback(@PathVariable Long id,@RequestParam String name){return service.updateThenRollback(id,name);}
}
