package com.sllub.icemocha.billing.domain;

import lombok.Builder;
import lombok.Getter;

import java.util.Objects;

@Getter
public class OrganizationUsage {
    private Long id;

    private final Long organizationId;

    private long contentsCount;

    @Builder
    private OrganizationUsage(Long id, Long organizationId, long contentsCount) {
        this.id = id;
        this.organizationId = Objects.requireNonNull(organizationId);
        this.contentsCount = contentsCount;
    }

    public static OrganizationUsage create(Long organizationId) {
        return OrganizationUsage.builder()
                .organizationId(organizationId)
                .contentsCount(0L)
                .build();
    }

    public void assignId(Long id) {
        if (this.id != null) throw new IllegalStateException("usage id already assigned");
        this.id = id;
    }

    public void incrementContents() {
        this.contentsCount++;
    }

    public void decrementContents() {
        if (this.contentsCount == 0) return;
        this.contentsCount--;
    }
}
