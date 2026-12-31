package com.globalbank.entity;

import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;

@MappedSuperclass
public abstract class BaseEntity {

    @Version
    private Long version;

    public BaseEntity() {
    }

    public BaseEntity(Long version) {
        this.version = version;
    }

    public Long getVersion() {
        return this.version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }
}