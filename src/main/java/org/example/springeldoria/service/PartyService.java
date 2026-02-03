package org.example.springeldoria.service;

import jakarta.transaction.Transactional;
import org.example.springeldoria.domain.LootItem;
import org.example.springeldoria.domain.Party;
import org.example.springeldoria.domain.PartyMember;
import org.example.springeldoria.dto.PartyCompletionResultDto;
import org.example.springeldoria.repository.PartyRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class PartyService {
    private final PartyRepository partyRepository;

    public PartyService(PartyRepository partyRepository) {
        this.partyRepository = partyRepository;
    }

    @Transactional
    public PartyCompletionResultDto completeParty(Long partyId){
        Party p = partyRepository.findById(partyId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Party no encontrada."));

        if (p.getCompleted()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La party esta completa");
        }

        List<PartyMember> partyMembers = p.getPartyMembers();

        if (partyMembers.isEmpty()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No hay miembros en la party");
        }

        List<LootItem> lootItems = p.getLootItems();

        if (lootItems.isEmpty()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No hay items");
        }

        



    }
}
