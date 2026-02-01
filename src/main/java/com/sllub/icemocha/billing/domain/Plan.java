package com.sllub.icemocha.billing.domain;

import com.sllub.icemocha.billing.domain.enums.PlanCode;
import com.sllub.icemocha.billing.domain.enums.PlanQuota;
import com.sllub.icemocha.billing.domain.enums.PlanStatus;
import lombok.Builder;
import lombok.Getter;

import java.util.Objects;

@Getter
public class Plan {
    private Long id;
    private final PlanCode code;
    private final String name;
    private final PlanQuota quota;
    private PlanStatus status;

    @Builder
    private Plan(Long id, PlanCode code, String name, PlanQuota quota, PlanStatus status) {
        this.id = id;
        this.code = Objects.requireNonNull(code);
        this.name = Objects.requireNonNull(name);
        this.quota = Objects.requireNonNull(quota);
        this.status = status;
    }

    public static Plan create(PlanCode code, String name, PlanQuota quota) {
        return Plan.builder()
                .code(code)
                .name(name)
                .quota(quota)
                .status(PlanStatus.ACTIVE)
                .build();
    }

    public void assignId(Long id) {
        if (this.id != null) throw new IllegalStateException("plan id already assigned");
        this.id = id;
    }

    public void deactivate() {
        this.status = PlanStatus.INACTIVE;
    }
}
