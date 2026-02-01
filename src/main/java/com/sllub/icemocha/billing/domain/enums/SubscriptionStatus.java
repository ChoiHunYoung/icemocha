package com.sllub.icemocha.billing.domain.enums;

import lombok.Getter;

public enum SubscriptionStatus {
    ACTIVE("현재 사용 중인 구독"),
    CANCELLED("취소된 구독(더 이상 사용 불가)"),
    EXPIRED("기간 만료로 종료된 구독");

    @Getter
    private final String description;

    SubscriptionStatus(String description) {
        this.description = description;
    }
}
