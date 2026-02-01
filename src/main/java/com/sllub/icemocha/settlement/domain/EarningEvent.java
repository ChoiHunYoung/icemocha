package com.sllub.icemocha.settlement.domain;

import com.sllub.icemocha.common.domain.enums.Currency;
import com.sllub.icemocha.settlement.domain.enums.EarningType;
import lombok.Builder;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;

public class EarningEvent {
    private Long id;

    private final Long organizationId;
    private final Long contentId;

    private EarningType type;

    /** 수익 통화 */
    private Currency currency;

    /** 정산 입력 금액(매출/비용) */
    private long amount;

    /**
     * 원본 발생 시각(절대 시점): 전 세계 공통
     */
    private final Instant occurredAt;

    /**
     * 정산/집계 기준 날짜(달력 개념): basisZoneId 기준으로 occurredAt을 변환한 날짜
     */
    private final LocalDate occurredOn;

    /**
     * occurredOn을 뽑아낸 기준 시간대 (조직 기본 timezone 추천)
     */
    private final ZoneId basisZoneId;

    private final Instant createdAt;

    @Builder
    private EarningEvent(
            Long id,
            Long organizationId,
            Long contentId,
            EarningType type,
            Currency currency,
            long amount,
            Instant occurredAt,
            LocalDate occurredOn,
            ZoneId basisZoneId,
            Instant createdAt
    ) {
        this.id = id;
        this.organizationId = Objects.requireNonNull(organizationId);
        this.contentId = Objects.requireNonNull(contentId);
        this.type = Objects.requireNonNull(type);
        this.currency = currency != null ? currency : Currency.USD;
        this.amount = amount;
        this.occurredAt = Objects.requireNonNull(occurredAt);
        this.occurredOn = Objects.requireNonNull(occurredOn);
        this.basisZoneId = Objects.requireNonNull(basisZoneId);
        this.createdAt = Objects.requireNonNull(createdAt);
    }

    public static EarningEvent create(
            Long organizationId,
            Long contentId,
            EarningType type,
            Currency currency,
            long amount,
            Instant occurredAt,
            ZoneId basisZoneId
    ) {
        LocalDate occurredOn = LocalDateTime.ofInstant(occurredAt, basisZoneId).toLocalDate();

        return EarningEvent.builder()
                .organizationId(organizationId)
                .contentId(contentId)
                .type(type)
                .currency(currency)
                .amount(amount)
                .occurredAt(occurredAt)
                .occurredOn(occurredOn)
                .basisZoneId(basisZoneId)
                .createdAt(Instant.now())
                .build();
    }

    public void assignId(Long id) {
        if (this.id != null) throw new IllegalStateException("earningEvent id already assigned");
        this.id = id;
    }
}
