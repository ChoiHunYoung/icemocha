package com.sllub.icemocha.accounts.domain;

import com.sllub.icemocha.accounts.domain.enums.MemberStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class Member {
    private Long id;
    private String email;
    private MemberStatus status;
    private final Instant createdAt;

    @Builder
    private Member(Long id, String email, MemberStatus status, Instant createdAt) {
        this.id = id;
        this.email = normalizeEmail(email);
        this.status = status;
        this.createdAt = createdAt;
    }

    public static Member create(String email) {
        return Member.builder()
                .email(email)
                .status(MemberStatus.ACTIVE)
                .createdAt(Instant.now())
                .build();
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }

    public void block() {
        this.status = MemberStatus.BLOCKED;
    }

    public void activate() {
        this.status = MemberStatus.ACTIVE;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member member)) return false;
        return Objects.equals(id, member.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
