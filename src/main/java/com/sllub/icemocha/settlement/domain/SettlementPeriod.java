package com.sllub.icemocha.settlement.domain;

import lombok.Getter;

import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZonedDateTime;

@Getter
public class SettlementPeriod {
    private final YearMonth yearMonth;
    private final ZoneId zoneId;

    private SettlementPeriod(YearMonth yearMonth, ZoneId zoneId) {
        this.yearMonth = yearMonth;
        this.zoneId = zoneId;
    }

    public static SettlementPeriod of(YearMonth yearMonth, ZoneId zoneId) {
        return new SettlementPeriod(yearMonth, zoneId);
    }

    /** 정산 시작 시점 (조직 기준) */
    public ZonedDateTime getStartAt() {
        return yearMonth
                .atDay(1)
                .atStartOfDay(zoneId);
    }

    /** 정산 종료 시점 (조직 기준, inclusive) - 해당 월의 마지막 나노초 */
    public ZonedDateTime getEndAt() {
        return yearMonth
                .atEndOfMonth()
                .atTime(23, 59, 59, 999_999_999)
                .atZone(zoneId);
    }
}
