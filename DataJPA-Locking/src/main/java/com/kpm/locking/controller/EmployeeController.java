package com.kpm.locking.controller;
import com.kpm.locking.entity.Employee; import com.kpm.locking.service.EmployeeService; import org.springframework.web.bind.annotation.*; import java.math.BigDecimal;
@RestController @RequestMapping("/api/employees") public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @GetMapping("/{id}") public Employee find(@PathVariable Long id){return service.find(id);}
 @PutMapping("/{id}/salary") public Employee salary(@PathVariable Long id,@RequestParam BigDecimal amount){return service.updateSalary(id,amount);}
}
