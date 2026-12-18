package com.kpm.entitylifecycle.controller;
import com.kpm.entitylifecycle.entity.Employee; import com.kpm.entitylifecycle.service.EmployeeService; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/employees") public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @GetMapping public List<Employee> all(){return service.all();}
 @PostMapping public Employee save(@RequestBody Employee e){return service.save(e);}
 @PutMapping("/{id}") public Employee update(@PathVariable Long id,@RequestParam String name){return service.update(id,name);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){service.delete(id);}
}
