package com.sllub.icemocha.settlement.domain;

import com.sllub.icemocha.common.domain.enums.Currency;
import com.sllub.icemocha.settlement.domain.enums.ContractMethod;
import com.sllub.icemocha.settlement.domain.enums.ContractStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Objects;

@Getter
public class Contract {
    private Long id;

    private final Long organizationId;

    private String name;
    private ContractStatus status;
    private ContractMethod method;

    /** 계약 통화 */
    private final Currency currency;

    /** MVP: DSL 원문을 그냥 저장(나중에 parser/validator로) */
    private String ruleDsl;

    private final Instant createdAt;

    /** 계약 활성화 시점 (UTC) */
    private Instant activatedAt;

    /** 계약 종료 시점 (UTC) */
    private Instant endedAt;

    /** 계약 적용 타임존 (조직 기준) - 계약 기간 판단 시 사용 */
    private final ZoneId timeZone;

    @Builder
    private Contract(
            Long id,
            Long organizationId,
            String name,
            ContractStatus status,
            ContractMethod method,
            Currency currency,
            String ruleDsl,
            Instant createdAt,
            Instant activatedAt,
            Instant endedAt,
            ZoneId timeZone
    ) {
        this.id = id;
        this.organizationId = Objects.requireNonNull(organizationId);
        this.name = Objects.requireNonNull(name);
        this.status = Objects.requireNonNull(status);
        this.method = Objects.requireNonNull(method);
        this.currency = currency != null ? currency : Currency.USD;
        this.ruleDsl = ruleDsl;
        this.createdAt = Objects.requireNonNull(createdAt);
        this.activatedAt = activatedAt;
        this.endedAt = endedAt;
        this.timeZone = timeZone != null ? timeZone : ZoneId.of("UTC");
    }

    public static Contract draft(Long organizationId, String name, ContractMethod method, Currency currency, String ruleDsl, ZoneId timeZone) {
        return Contract.builder()
                .organizationId(organizationId)
                .name(name)
                .status(ContractStatus.DRAFT)
                .method(method)
                .currency(currency)
                .ruleDsl(ruleDsl)
                .createdAt(Instant.now())
                .timeZone(timeZone)
                .build();
    }

    public void assignId(Long id) {
        if (this.id != null) throw new IllegalStateException("contract id already assigned");
        this.id = id;
    }

    public void activate() {
        if (this.status != ContractStatus.DRAFT) {
            throw new IllegalStateException("only draft contract can be activated");
        }
        this.status = ContractStatus.ACTIVE;
        this.activatedAt = Instant.now();
    }

    public void end() {
        if (this.status != ContractStatus.ACTIVE) return;
        this.status = ContractStatus.ENDED;
        this.endedAt = Instant.now();
    }

    public void changeRuleDsl(String ruleDsl) {
        if (this.status == ContractStatus.ACTIVE) {
            throw new IllegalStateException("cannot change rule of active contract; create new version");
        }
        this.ruleDsl = ruleDsl;
    }

    /** 계약 활성화 시점 (조직 타임존 기준) */
    public ZonedDateTime getActivatedAtLocal() {
        return activatedAt != null ? activatedAt.atZone(timeZone) : null;
    }

    /** 계약 종료 시점 (조직 타임존 기준) */
    public ZonedDateTime getEndedAtLocal() {
        return endedAt != null ? endedAt.atZone(timeZone) : null;
    }
}
