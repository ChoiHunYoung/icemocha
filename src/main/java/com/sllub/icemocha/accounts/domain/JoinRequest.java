package com.sllub.icemocha.accounts.domain;

import com.sllub.icemocha.accounts.domain.enums.JoinRequestStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class JoinRequest {
    private Long id;
    private final Long organizationId;
    private final String email;

    private JoinRequestStatus status;
    private final Instant requestedAt;
    private Long handledByMemberId;
    private Instant handledAt;

    @Builder
    private JoinRequest(Long id, Long organizationId, String email, JoinRequestStatus status, Instant requestedAt, Long handledByMemberId, Instant handledAt) {
        this.id = id;
        this.organizationId = organizationId;
        this.email = normalizeEmail(email);
        this.status = status;
        this.requestedAt = requestedAt;
        this.handledByMemberId = handledByMemberId;
        this.handledAt = handledAt;
    }

    public static JoinRequest create(Long organizationId, String email) {
        return JoinRequest.builder()
                .organizationId(organizationId)
                .email(email)
                .status(JoinRequestStatus.PENDING)
                .requestedAt(Instant.now())
                .build();
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }

    /** 관리자 승인 */
    public void approve(Long adminMemberId) {
        this.status = JoinRequestStatus.APPROVED;
        this.handledByMemberId = adminMemberId;
        this.handledAt = Instant.now();
    }

    /** 관리자 거절 */
    public void reject(Long adminMemberId) {
        this.status = JoinRequestStatus.REJECTED;
        this.handledByMemberId = adminMemberId;
        this.handledAt = Instant.now();
    }

    /** 신청자 본인이 취소 */
    public void cancel() {
        this.status = JoinRequestStatus.CANCELLED;
        this.handledAt = Instant.now();
    }

    public boolean isPending() {
        return this.status == JoinRequestStatus.PENDING;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof JoinRequest that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
