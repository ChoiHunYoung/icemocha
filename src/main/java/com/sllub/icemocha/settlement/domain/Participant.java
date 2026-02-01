package com.sllub.icemocha.settlement.domain;

import com.sllub.icemocha.settlement.domain.enums.ParticipantType;
import lombok.Builder;
import lombok.Getter;

import java.util.Objects;

@Getter
public class Participant {
    private Long id;

    private final Long organizationId;

    private ParticipantType type;
    private String displayName;

    /** 선택: Member와 연결(없을 수도 있음) */
    private Long memberId;

    @Builder
    private Participant(
            Long id,
            Long organizationId,
            ParticipantType type,
            String displayName,
            Long memberId
    ) {
        this.id = id;
        this.organizationId = Objects.requireNonNull(organizationId);
        this.type = Objects.requireNonNull(type);
        this.displayName = Objects.requireNonNull(displayName);
        this.memberId = memberId;
    }

    public static Participant create(Long organizationId, ParticipantType type, String displayName, Long memberId) {
        return Participant.builder()
                .organizationId(organizationId)
                .type(type)
                .displayName(displayName)
                .memberId(memberId)
                .build();
    }

    public void assignId(Long id) {
        if (this.id != null) throw new IllegalStateException("participant id already assigned");
        this.id = id;
    }
}
