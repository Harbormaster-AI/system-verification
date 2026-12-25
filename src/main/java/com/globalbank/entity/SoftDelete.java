package com.globalbank.entity;

import java.time.Instant;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class SoftDeleteEntity extends AuditableEntity {

    private boolean deleted = false;

    private String deletedBy;

    private Instant deletedDate;

    public SoftDeleteEntity() {
        super();
    }

    public SoftDeleteEntity(Long version) {
        super(version);
    }

    public boolean getDeleted() {
        return this.deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public String getDeletedBy() {
        return this.deletedBy;
    }

    public void setDeletedBy(String deletedBy) {
        this.deletedBy = deletedBy;
    }

    public Instant getDeletedDate() {
        return this.deletedDate;
    }

    public void setDeletedDate(Instant deletedDate) {
        this.deletedDate = deletedDate;
    }
}