package com.sllub.icemocha.settlement.domain.enums;

import lombok.Getter;

public enum SettlementStatus {
    DRAFT("정산이 계산되었지만 확정 전(재정산 가능)"),
    FINALIZED("정산이 확정된 상태(결과 변경 불가; 재정산은 새 정산으로)");

    @Getter
    private final String description;

    SettlementStatus(String description) {
        this.description = description;
    }
}
