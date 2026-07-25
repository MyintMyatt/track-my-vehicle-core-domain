package dev.orion.core.domain.configuration;

import dev.orion.core.domain.auditor.Auditor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.AnonymousAuthenticationToken;

import java.util.Optional;

public class SecurityAuditoryAware implements AuditorAware<Auditor> {
    @Override
    public Optional<Auditor> getCurrentAuditor() {

        var authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (authentication == null
                || authentication instanceof AnonymousAuthenticationToken
                || !authentication.isAuthenticated()) {
            return Optional.empty();
        }

        return Optional.of(
                Auditor.builder()
                        .userName(authentication.getName())
                        .fullName(String.valueOf(authentication.getDetails()))
                        .build()
        );
    }
}
