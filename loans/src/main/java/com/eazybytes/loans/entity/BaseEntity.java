package com.eazybytes.loans.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class BaseEntity {
    @Column(name="created_by", updatable = false)
    @CreatedBy
    private String createdBy;
    @Column(name="created_at", updatable = false)
    @CreatedDate
    private LocalDateTime createdAt;
    @Column(name="updated_at", insertable = false)
    @LastModifiedBy
    private String updatedBy;
    @LastModifiedDate
    @Column(name="updated_by", insertable = false)
    private LocalDateTime updatedAt;
}
