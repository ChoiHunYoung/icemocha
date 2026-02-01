package com.sllub.icemocha.common.domain.enums;

import lombok.Getter;

/**
 * ISO 4217 통화 코드
 */
@Getter
public enum Currency {
    USD("US Dollar", "$"),
    EUR("Euro", "€"),
    KRW("South Korean Won", "₩"),
    JPY("Japanese Yen", "¥"),
    GBP("British Pound", "£"),
    CNY("Chinese Yuan", "¥"),
    AUD("Australian Dollar", "A$"),
    CAD("Canadian Dollar", "C$"),
    CHF("Swiss Franc", "CHF"),
    HKD("Hong Kong Dollar", "HK$"),
    SGD("Singapore Dollar", "S$"),
    TWD("New Taiwan Dollar", "NT$");

    private final String displayName;
    private final String symbol;

    Currency(String displayName, String symbol) {
        this.displayName = displayName;
        this.symbol = symbol;
    }

    /**
     * ISO 4217 코드 반환 (enum 이름)
     */
    public String getCode() {
        return this.name();
    }
}
