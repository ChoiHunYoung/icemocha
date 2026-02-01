package com.sllub.icemocha.settlement.domain.enums;

import lombok.Getter;

public enum ParticipantType {
    INDIVIDUAL("개인(출연자/스태프 등)"),
    COMPANY("법인(외주사/에이전시 등)");

    @Getter
    private final String description;

    ParticipantType(String description) {
        this.description = description;
    }
}
