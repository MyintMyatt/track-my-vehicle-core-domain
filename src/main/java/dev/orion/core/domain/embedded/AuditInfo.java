package dev.orion.core.domain.embedded;

import dev.orion.core.domain.auditor.Auditor;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Data
@Embeddable
public class AuditInfo {

    private boolean deleted;

    @CreatedDate
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @CreatedBy
    @AttributeOverrides({
            @AttributeOverride(name = "userName", column = @Column(name = "created_user_id")),
            @AttributeOverride(name = "fullName", column = @Column(name = "created_user_name"))
    })
    @Embedded
    private Auditor createdBy;

    @LastModifiedDate
    @Column(name = "updated_at", insertable = false)
    private LocalDateTime updateAt;

    @LastModifiedBy
    @AttributeOverrides({
            @AttributeOverride(name = "userName", column = @Column(name = "updated_user_id")),
            @AttributeOverride(name = "fullName", column = @Column(name = "updated_user_name"))
    })
    @Embedded
    private Auditor updateBy;
}
