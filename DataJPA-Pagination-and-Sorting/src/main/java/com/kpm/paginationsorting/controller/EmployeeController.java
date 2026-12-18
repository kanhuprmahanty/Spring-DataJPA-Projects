package com.kpm.paginationsorting.controller;
import com.kpm.paginationsorting.entity.Employee; import com.kpm.paginationsorting.service.EmployeeService;
import org.springframework.web.bind.annotation.*; import org.springframework.data.domain.Page; import java.util.List;
@RestController @RequestMapping("/api/employees") public class EmployeeController {
 private final EmployeeService service; public EmployeeController(EmployeeService service){this.service=service;}
 @GetMapping("/page") public Page<Employee> page(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="5") int size){return service.page(page,size);}
 @GetMapping("/sort") public List<Employee> sort(@RequestParam(defaultValue="salary") String field,@RequestParam(defaultValue="desc") String direction){return service.sort(field,direction.equalsIgnoreCase("asc"));}
}
