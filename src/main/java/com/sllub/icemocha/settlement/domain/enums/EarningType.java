package com.sllub.icemocha.settlement.domain.enums;

import lombok.Getter;

public enum EarningType {
    REVENUE("매출(플랫폼 정산/광고/스폰서 등)"),
    COST("비용(제작비/마케팅비 등)"),
    ADJUSTMENT("정정/조정 항목");

    @Getter
    private final String description;

    EarningType(String description) {
        this.description = description;
    }
}
