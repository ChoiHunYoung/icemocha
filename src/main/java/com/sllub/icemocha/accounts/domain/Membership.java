package com.sllub.icemocha.accounts.domain;

import com.sllub.icemocha.accounts.domain.enums.MembershipRole;
import com.sllub.icemocha.accounts.domain.enums.MembershipStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class Membership {
    private Long id;
    private final Long memberId;
    private final Long organizationId;

    private MembershipRole role;
    private MembershipStatus status;

    private final Instant joinedAt;
    private Instant leftAt;

    @Builder
    private Membership(Long id, Long memberId, Long organizationId, MembershipRole role, MembershipStatus status,
                       Instant joinedAt, Instant leftAt) {
        this.id = id;
        this.memberId = memberId;
        this.organizationId = organizationId;
        this.role = role;
        this.status = status;
        this.joinedAt = joinedAt;
        this.leftAt = leftAt;
    }

    public static Membership create(Long memberId, Long organizationId, MembershipRole role) {
        return Membership.builder()
                .memberId(memberId)
                .organizationId(organizationId)
                .role(role)
                .status(MembershipStatus.ACTIVE)
                .joinedAt(Instant.now())
                .build();
    }

    public void changeRole(MembershipRole role) {
        this.role = role;
    }

    public void leave() {
        this.status = MembershipStatus.LEFT;
        this.leftAt = Instant.now();
    }

    public void suspend() {
        this.status = MembershipStatus.SUSPENDED;
    }

    public boolean isActive() {
        return this.status == MembershipStatus.ACTIVE;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Membership that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
