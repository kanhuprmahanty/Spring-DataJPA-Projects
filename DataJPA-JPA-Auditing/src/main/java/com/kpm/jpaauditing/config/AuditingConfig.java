package com.kpm.jpaauditing.config;
import org.springframework.context.annotation.Configuration; import org.springframework.data.domain.AuditorAware; import org.springframework.data.jpa.repository.config.EnableJpaAuditing; import org.springframework.context.annotation.Bean; import java.util.Optional;
@Configuration @EnableJpaAuditing
public class AuditingConfig {
 @Bean AuditorAware<String> auditorAware(){return () -> Optional.of("system-user");}
}
