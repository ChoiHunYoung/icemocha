package com.sllub.icemocha.accounts.domain.enums;

public enum MemberStatus {
    ACTIVE("정상적으로 사용 가능한 회원"),
    BLOCKED("정책 위반 또는 운영에 의해 차단된 회원");

    private final String description;

    MemberStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
