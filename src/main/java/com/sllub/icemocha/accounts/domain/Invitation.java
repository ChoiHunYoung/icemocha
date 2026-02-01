package com.sllub.icemocha.accounts.domain;

import com.sllub.icemocha.accounts.domain.enums.InvitationStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class Invitation {
    private Long id;
    private final Long organizationId;
    private final String email;

    private InvitationStatus status;
    private final String token;
    private final Instant expiresAt;
    private final Long invitedByMemberId;

    @Builder
    private Invitation(
            Long id,
            Long organizationId,
            String email,
            InvitationStatus status,
            String token,
            Instant expiresAt,
            Long invitedByMemberId
    ) {
        this.id = id;
        this.organizationId = organizationId;
        this.email = email.trim().toLowerCase();
        this.token = token;
        this.expiresAt = expiresAt;
        this.invitedByMemberId = invitedByMemberId;
        this.status = status;
    }

    public static Invitation create(Long organizationId, String email, String token, Instant expiresAt, Long invitedByMemberId) {
        return Invitation.builder()
                .organizationId(organizationId)
                .email(email)
                .status(InvitationStatus.PENDING)
                .token(token)
                .expiresAt(expiresAt)
                .invitedByMemberId(invitedByMemberId)
                .build();
    }

    public boolean isExpired() {
        return Instant.now().isAfter(expiresAt);
    }

    public void accept() {
        this.status = InvitationStatus.ACCEPTED;
    }

    public void cancel() {
        this.status = InvitationStatus.CANCELLED;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Invitation that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
