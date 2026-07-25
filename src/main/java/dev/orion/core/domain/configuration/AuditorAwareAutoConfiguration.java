package dev.orion.core.domain.configuration;

import dev.orion.core.domain.auditor.Auditor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@AutoConfiguration
@EnableJpaAuditing
public class AuditorAwareAutoConfiguration {

    @Bean
    AuditorAware<Auditor> auditorAware(){
        return new SecurityAuditoryAware();
    }
}
