package com.sllub.icemocha.accounts.domain;

import com.sllub.icemocha.common.domain.enums.Currency;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.time.ZoneId;
import java.util.Objects;

@Getter
public class Organization {
    private Long id;
    private final String name;
    private final Long createdByMemberId;
    private final Instant createdAt;

    /** 조직의 기본 타임존 (정산, 계약 등에 사용) */
    private final ZoneId timeZone;

    /** 조직의 기본 통화 */
    private final Currency defaultCurrency;

    @Builder
    private Organization(Long id, String name, Long createdByMemberId, Instant createdAt, ZoneId timeZone, Currency defaultCurrency) {
        this.id = id;
        this.name = name;
        this.createdByMemberId = createdByMemberId;
        this.createdAt = createdAt;
        this.timeZone = timeZone != null ? timeZone : ZoneId.of("UTC");
        this.defaultCurrency = defaultCurrency != null ? defaultCurrency : Currency.USD;
    }

    public static Organization create(String name, Long createdByMemberId, Instant createdAt, ZoneId timeZone, Currency defaultCurrency) {
        return Organization.builder()
                .name(name)
                .createdByMemberId(createdByMemberId)
                .createdAt(createdAt)
                .timeZone(timeZone)
                .defaultCurrency(defaultCurrency)
                .build();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Organization that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
