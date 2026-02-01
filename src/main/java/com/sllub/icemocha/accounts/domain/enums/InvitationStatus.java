package com.sllub.icemocha.accounts.domain.enums;

public enum InvitationStatus {
    PENDING("초대가 발송되어 수락을 기다리는 상태"),
    ACCEPTED("초대가 수락된 상태"),
    EXPIRED("유효기간이 만료된 초대"),
    CANCELLED("관리자에 의해 취소된 초대");

    private final String description;

    InvitationStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
