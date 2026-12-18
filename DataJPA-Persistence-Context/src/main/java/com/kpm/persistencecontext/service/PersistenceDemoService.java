package com.kpm.persistencecontext.service;
import com.kpm.persistencecontext.entity.Employee; import jakarta.persistence.EntityManager; import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class PersistenceDemoService {
 @PersistenceContext private EntityManager em;
 @Transactional public Employee persist(String name,String email){Employee e=new Employee(name,email,"IT",java.math.BigDecimal.ZERO);em.persist(e);em.flush();return e;}
 @Transactional public Employee detachMerge(Long id,String name){Employee e=em.find(Employee.class,id);em.detach(e);e.setName(name);return em.merge(e);}
 @Transactional public String clear(Long id){em.find(Employee.class,id);em.clear();return "Persistence context cleared; managed entities are now detached.";}
 @Transactional public Employee refresh(Long id){Employee e=em.find(Employee.class,id);em.refresh(e);return e;}
}
