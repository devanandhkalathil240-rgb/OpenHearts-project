package com.openhearts.open_hearts.controller;

import com.openhearts.open_hearts.dto.MatchRequestDTO;
import com.openhearts.open_hearts.dto.MatchResponseDTO;
import com.openhearts.open_hearts.service.MatchingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchingController {

    @Autowired
    private MatchingService matchingService;

    @PostMapping("/find")
    public ResponseEntity<List<MatchResponseDTO>> findMatches(@RequestBody MatchRequestDTO request) {
        List<MatchResponseDTO> topMatches = matchingService.findTopMatches(request);
        return ResponseEntity.ok(topMatches);
    }
}