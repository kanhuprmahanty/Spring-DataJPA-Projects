package com.kpm.dynamicqueries.repository;
import com.kpm.dynamicqueries.entity.Employee; import org.springframework.data.jpa.domain.Specification; import java.math.BigDecimal;
public class EmployeeSpecifications {
 public static Specification<Employee> department(String value){return (r,q,c)->value==null||value.isBlank()?c.conjunction():c.equal(r.get("department"),value);}
 public static Specification<Employee> nameContains(String value){return (r,q,c)->value==null||value.isBlank()?c.conjunction():c.like(c.lower(r.get("name")),"%"+value.toLowerCase()+"%");}
 public static Specification<Employee> minimumSalary(BigDecimal value){return (r,q,c)->value==null?c.conjunction():c.greaterThanOrEqualTo(r.get("salary"),value);}
}
