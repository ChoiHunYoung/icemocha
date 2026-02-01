package com.sllub.icemocha.settlement.domain.enums;

import lombok.Getter;

public enum ContentStatus {
    ACTIVE("정산 대상으로 운영 중인 콘텐츠"),
    ARCHIVED("더 이상 운영하지 않으며 신규 정산 입력을 받지 않는 콘텐츠");

    @Getter
    private final String description;

    ContentStatus(String description) {
        this.description = description;
    }
}