package com.sllub.icemocha.settlement.domain.enums;

import lombok.Builder;
import lombok.Getter;

import java.util.Objects;

@Getter
public class SettlementLine {
    private final Long participantId;
    private final long amount;
    private final String currency;

    @Builder
    private SettlementLine(Long participantId, long amount, String currency) {
        this.participantId = Objects.requireNonNull(participantId);
        this.amount = amount;
        this.currency = Objects.requireNonNull(currency);
    }

    public static SettlementLine of(Long participantId, long amount, String currency) {
        return SettlementLine.builder()
                .participantId(participantId)
                .amount(amount)
                .currency(currency)
                .build();
    }
}
