package com.sllub.icemocha.settlement.domain;

import com.sllub.icemocha.common.domain.enums.Currency;
import com.sllub.icemocha.settlement.domain.enums.SettlementLine;
import com.sllub.icemocha.settlement.domain.enums.SettlementStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
public class Settlement {
    private Long id;

    private final Long organizationId;
    private final Long contentId;
    private final Long contractId;

    private final SettlementPeriod period;

    private SettlementStatus status;

    /** 정산 통화 */
    private final Currency currency;

    private final List<SettlementLine> lines;

    private final Instant createdAt;
    private Instant finalizedAt;

    @Builder
    private Settlement(
            Long id,
            Long organizationId,
            Long contentId,
            Long contractId,
            SettlementPeriod period,
            SettlementStatus status,
            Currency currency,
            List<SettlementLine> lines,
            Instant createdAt,
            Instant finalizedAt
    ) {
        this.id = id;
        this.organizationId = Objects.requireNonNull(organizationId);
        this.contentId = Objects.requireNonNull(contentId);
        this.contractId = Objects.requireNonNull(contractId);
        this.period = Objects.requireNonNull(period);
        this.status = Objects.requireNonNull(status);
        this.currency = currency != null ? currency : Currency.USD;
        this.lines = new ArrayList<>(Objects.requireNonNull(lines));
        this.createdAt = Objects.requireNonNull(createdAt);
        this.finalizedAt = finalizedAt;
    }

    public static Settlement draft(Long organizationId, Long contentId, Long contractId, YearMonth yearMonth, ZoneId zoneId, Currency currency) {
        return Settlement.builder()
                .organizationId(organizationId)
                .contentId(contentId)
                .contractId(contractId)
                .period(SettlementPeriod.of(yearMonth, zoneId))
                .status(SettlementStatus.DRAFT)
                .currency(currency)
                .lines(List.of())
                .createdAt(Instant.now())
                .build();
    }

    public void assignId(Long id) {
        if (this.id != null) throw new IllegalStateException("settlement id already assigned");
        this.id = id;
    }

    public void replaceLines(List<SettlementLine> newLines) {
        if (this.status != SettlementStatus.DRAFT) {
            throw new IllegalStateException("only draft settlement can be recalculated");
        }
        this.lines.clear();
        this.lines.addAll(newLines);
    }

    public void finalizeSettlement() {
        if (this.status != SettlementStatus.DRAFT) return;
        this.status = SettlementStatus.FINALIZED;
        this.finalizedAt = Instant.now();
    }
}
