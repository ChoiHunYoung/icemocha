package com.sllub.icemocha.billing.domain;

import com.sllub.icemocha.billing.domain.enums.PlanCode;
import com.sllub.icemocha.billing.domain.enums.SubscriptionStatus;
import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class Subscription {
    private Long id;

    private final Long organizationId;

    private PlanCode planCode;
    private SubscriptionStatus status;

    private final Instant startedAt;
    private Instant endedAt;

    @Builder
    private Subscription(
            Long id,
            Long organizationId,
            PlanCode planCode,
            SubscriptionStatus status,
            Instant startedAt,
            Instant endedAt
    ) {
        this.id = id;
        this.organizationId = Objects.requireNonNull(organizationId);
        this.planCode = Objects.requireNonNull(planCode);
        this.status = Objects.requireNonNull(status);
        this.startedAt = Objects.requireNonNull(startedAt);
        this.endedAt = endedAt;
    }

    public static Subscription create(Long organizationId, PlanCode initialPlanCode) {
        return Subscription.builder()
                .organizationId(organizationId)
                .planCode(initialPlanCode)
                .status(SubscriptionStatus.ACTIVE)
                .startedAt(Instant.now())
                .build();
    }

    public void assignId(Long id) {
        if (this.id != null) throw new IllegalStateException("subscription id already assigned");
        this.id = id;
    }

    public void changePlan(PlanCode newPlanCode) {
        if (this.status != SubscriptionStatus.ACTIVE) {
            throw new IllegalStateException("only active subscription can change plan");
        }
        this.planCode = Objects.requireNonNull(newPlanCode);
    }

    public void cancel() {
        if (this.status != SubscriptionStatus.ACTIVE) {
            throw new IllegalStateException("only active subscription can be cancelled");
        }
        this.status = SubscriptionStatus.CANCELLED;
        this.endedAt = Instant.now();
    }

    public void expire() {
        if (this.status != SubscriptionStatus.ACTIVE) return;
        this.status = SubscriptionStatus.EXPIRED;
        this.endedAt = Instant.now();
    }

    public boolean isActive() {
        return this.status == SubscriptionStatus.ACTIVE;
    }
}
