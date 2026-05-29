package dev.orion.auditor;

import dev.orion.embedded.AuditInfo;
import jakarta.persistence.Embedded;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@MappedSuperclass
@Data
@EntityListeners(value = AuditingEntityListener.class)
public class AuditoryEntity {

    @Embedded
    private AuditInfo auditInfo = new AuditInfo();
}
