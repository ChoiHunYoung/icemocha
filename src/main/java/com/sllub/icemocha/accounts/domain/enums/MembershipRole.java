package com.sllub.icemocha.accounts.domain.enums;

public enum MembershipRole {
    ADMIN("조직 관리자, 멤버 초대 및 권한 관리 가능"),
    MEMBER("일반 조직 구성원");

    private final String description;

    MembershipRole(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
