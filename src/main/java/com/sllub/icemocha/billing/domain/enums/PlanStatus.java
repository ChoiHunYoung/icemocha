package com.sllub.icemocha.billing.domain.enums;

import lombok.Getter;

public enum PlanStatus {
    ACTIVE("신규 구독에 사용 가능한 상태"),
    INACTIVE("더 이상 신규 구독에 사용하지 않는 상태(기존 구독은 유지 가능)");

    @Getter
    private final String description;

    PlanStatus(String description) {
        this.description = description;
    }
}
