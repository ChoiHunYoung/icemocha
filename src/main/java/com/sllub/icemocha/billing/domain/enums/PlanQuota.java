package com.sllub.icemocha.billing.domain.enums;

import lombok.Getter;

@Getter
public class PlanQuota {
    private final int maxContents;

    public PlanQuota(int maxContents) {
        if (maxContents < -1) throw new IllegalArgumentException("maxContents must be -1 or >= 0");
        this.maxContents = maxContents;
    }

    public boolean isUnlimitedContents() {
        return maxContents == -1;
    }
}
