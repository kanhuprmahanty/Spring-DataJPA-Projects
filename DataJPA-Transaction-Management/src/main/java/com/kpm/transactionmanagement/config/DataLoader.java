package com.kpm.transactionmanagement.config;
import com.kpm.transactionmanagement.entity.Employee; import com.kpm.transactionmanagement.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
import java.math.BigDecimal;
@Configuration public class DataLoader {
 @Bean CommandLineRunner seed(EmployeeRepository repository){return args -> {
  if(repository.count()==0) {
   repository.save(new Employee("Aarav Sharma","aarav@example.com","IT",new BigDecimal("65000")));
   repository.save(new Employee("Priya Das","priya@example.com","HR",new BigDecimal("48000")));
   repository.save(new Employee("Rohan Patil","rohan@example.com","IT",new BigDecimal("82000")));
   repository.save(new Employee("Sneha Rao","sneha@example.com","Finance",new BigDecimal("56000")));
   repository.save(new Employee("Meera Nair","meera@example.com","HR",new BigDecimal("72000")));
   repository.save(new Employee("Kiran Kumar","kiran@example.com","IT",new BigDecimal("45000")));
  }
 };}
}
