package com.sllub.icemocha.billing.domain.enums;

import lombok.Getter;

public enum PlanCode {
    FREE("무료 플랜"),
    STARTER("소규모 팀 플랜"),
    PRO("프로페셔널 플랜");

    @Getter
    private final String description;

    PlanCode(String description) {
        this.description = description;
    }
}
