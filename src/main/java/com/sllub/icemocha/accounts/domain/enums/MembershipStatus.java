package com.sllub.icemocha.accounts.domain.enums;

public enum MembershipStatus {
    ACTIVE("조직에 정상적으로 소속된 상태"),
    LEFT("조직에서 탈퇴한 상태"),
    SUSPENDED("일시적으로 활동이 제한된 상태");

    private final String description;

    MembershipStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
