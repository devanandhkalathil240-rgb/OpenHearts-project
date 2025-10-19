package com.openhearts.open_hearts.controller;

import com.openhearts.open_hearts.dto.MatchRequestDTO;
import com.openhearts.open_hearts.dto.MatchResponseDTO;
import com.openhearts.open_hearts.service.MatchingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import java.util.List;

@Controller
public class WebController {

    @Autowired
    private MatchingService matchingService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("appName", "Open Hearts");
        return "index";
    }

    /**
     * Displays the form for finding matches.
     */
    @GetMapping("/find")
    public String showMatchForm(Model model) {
        // This is the only part that changed.
        // We removed the line that set coreValues.
        model.addAttribute("requestUser", new MatchRequestDTO());
        return "find-matches";
    }

    /**
     * Processes the form submission and displays the results.
     */
    @PostMapping("/find-my-matches")
    public String findUserMatches(@ModelAttribute("requestUser") MatchRequestDTO request, Model model) {
        List<MatchResponseDTO> topMatches = matchingService.findTopMatches(request);
        model.addAttribute("matches", topMatches);
        return "matches-result";
    }
}