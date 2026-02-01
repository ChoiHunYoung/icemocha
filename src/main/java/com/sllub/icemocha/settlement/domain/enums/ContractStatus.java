package com.sllub.icemocha.settlement.domain.enums;

import lombok.Getter;

public enum ContractStatus {
    DRAFT("초안 상태(편집 가능)"),
    ACTIVE("적용 중인 계약"),
    ENDED("종료된 계약(이력 보관)");

    @Getter
    private final String description;

    ContractStatus(String description) {
        this.description = description;
    }
}
