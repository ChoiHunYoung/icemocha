package com.sllub.icemocha.billing.domain;

import com.sllub.icemocha.billing.domain.enums.PlanQuota;
import lombok.Getter;

@Getter
public class ContentQuotaPolicy {
    public void validateCanCreateContent(Plan plan, long currentContentsCount) {
        PlanQuota quota = plan.getQuota();

        if (quota.isUnlimitedContents()) {
            return;
        }

        int max = quota.getMaxContents();

        // TODO(hunyoung 2026-02-01): 추후 exception 추가
        if (currentContentsCount >= max) {
//            throw new QuotaExceededException(
//                    "content quota exceeded: current=" + currentContentsCount + ", max=" + max
//            );
        }
    }
}
