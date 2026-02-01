package com.sllub.icemocha.settlement.domain.enums;

import lombok.Getter;

public enum ContractMethod {
    FIXED_RATIO("수익을 고정 비율로 분배"),
    FIXED_AMOUNT("참여자에게 고정 금액 지급"),
    TIERED_RATIO("구간별/조건별 비율 분배"),
    CUSTOM_DSL("DSL 기반 커스텀 규칙");

    @Getter
    private final String description;

    ContractMethod(String description) {
        this.description = description;
    }
}
