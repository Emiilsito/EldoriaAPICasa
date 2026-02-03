package org.example.springeldoria.dto;

import org.example.springeldoria.domain.HunterRank;
import org.example.springeldoria.domain.PartyMemberRole;

public record MemberRewardDto(
        Long hunterId,
        String nickname,
        PartyMemberRole role,
        Integer goldEarned
) {
}
