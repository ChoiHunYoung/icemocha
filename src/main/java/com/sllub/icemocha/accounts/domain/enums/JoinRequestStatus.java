package com.sllub.icemocha.accounts.domain.enums;

public enum JoinRequestStatus {
    PENDING("조직 가입 요청이 접수되어 검토를 기다리는 상태"),
    APPROVED("관리자에 의해 가입 요청이 승인된 상태"),
    REJECTED("관리자에 의해 가입 요청이 거절된 상태"),
    CANCELLED("요청자가 스스로 가입 요청을 취소한 상태");

    private final String description;

    JoinRequestStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
