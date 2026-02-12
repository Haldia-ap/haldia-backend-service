package com.haldia.db.audits;

import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.AuditorAware;

@Slf4j
public class AuditorUser implements AuditorAware<String> {
    @Override
    public Optional<String> getCurrentAuditor() {
        String user ="system";
        return Optional.of(user);
    }
}
