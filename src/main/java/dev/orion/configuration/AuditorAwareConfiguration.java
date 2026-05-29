package dev.orion.configuration;

import dev.orion.auditor.Auditor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.AnonymousAuthenticationToken;

import java.util.Optional;

public class AuditorAwareConfiguration implements AuditorAware<Auditor> {
    @Override
    public Optional<Auditor> getCurrentAuditor() {
        var context = SecurityContextHolder.getContext();

        if (null != context && null != context.getAuthentication() && !(context.getAuthentication() instanceof AnonymousAuthenticationToken) && context.getAuthentication().isAuthenticated()){
            var authentication = context.getAuthentication();
            return Optional.of(
                    Auditor.builder()
                            .userName(authentication.getName())
                            .fullName(Optional.ofNullable(authentication.getDetails()).toString())
                            .build()
            );
        }

            return Optional.empty();
    }
}
