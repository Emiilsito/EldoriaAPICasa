package org.example.springeldoria.dto;

import java.time.LocalDate;
import java.util.List;

public record PartyCompletionResultDto(
        Long partyId,
        String questTitle,
        LocalDate completedAt,
        Integer totalGold,
        Integer distributedGold,
        List<MemberRewardDto> memberRewards
) {
}
