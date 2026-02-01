package com.sllub.icemocha.settlement.domain;

import com.sllub.icemocha.settlement.domain.enums.ContentStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class Content {
    private Long id;

    private final Long organizationId;

    private String title;
    private ContentStatus status;

    /** 기본 적용 계약 */
    private Long contractId;

    private final Instant createdAt;

    @Builder
    private Content(
            Long id,
            Long organizationId,
            String title,
            ContentStatus status,
            Long contractId,
            Instant createdAt
    ) {
        this.id = id;
        this.organizationId = Objects.requireNonNull(organizationId);
        this.title = Objects.requireNonNull(title);
        this.status = Objects.requireNonNull(status);
        this.contractId = contractId;
        this.createdAt = Objects.requireNonNull(createdAt);
    }

    public static Content create(Long organizationId, String title, Long contractId) {
        return Content.builder()
                .organizationId(organizationId)
                .title(title)
                .status(ContentStatus.ACTIVE)
                .contractId(contractId)
                .createdAt(Instant.now())
                .build();
    }

    public void assignId(Long id) {
        if (this.id != null) throw new IllegalStateException("content id already assigned");
        this.id = id;
    }

    public void archive() {
        this.status = ContentStatus.ARCHIVED;
    }

    public void changeContract(Long contractId) {
        this.contractId = contractId;
    }
}
