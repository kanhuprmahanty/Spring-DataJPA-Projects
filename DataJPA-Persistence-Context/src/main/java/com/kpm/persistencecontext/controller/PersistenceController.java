package com.kpm.persistencecontext.controller;
import com.kpm.persistencecontext.entity.Employee; import com.kpm.persistencecontext.service.PersistenceDemoService; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/demo") public class PersistenceController {
 private final PersistenceDemoService service; public PersistenceController(PersistenceDemoService service){this.service=service;}
 @PostMapping("/persist") public Employee persist(@RequestParam String name,@RequestParam String email){return service.persist(name,email);}
 @PutMapping("/{id}/detach-merge") public Employee merge(@PathVariable Long id,@RequestParam String name){return service.detachMerge(id,name);}
 @PostMapping("/{id}/clear") public String clear(@PathVariable Long id){return service.clear(id);}
 @PostMapping("/{id}/refresh") public Employee refresh(@PathVariable Long id){return service.refresh(id);}
}
