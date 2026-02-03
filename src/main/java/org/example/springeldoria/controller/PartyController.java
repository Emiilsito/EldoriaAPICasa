package org.example.springeldoria.controller;

import org.apache.coyote.Response;
import org.example.springeldoria.dto.PartyCompletionResultDto;
import org.example.springeldoria.service.PartyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/parties")
public class PartyController {
    private final PartyService partyService;

    public PartyController(PartyService partyService) {
        this.partyService = partyService;
    }

    @PostMapping("/{partyId}/complete")
    public ResponseEntity<PartyCompletionResultDto> partyCompletedAndGoldReparted(@PathVariable Long partyId){
        return ResponseEntity.of()
    }

}
