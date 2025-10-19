package com.openhearts.open_hearts.service;

import com.openhearts.open_hearts.dto.MatchRequestDTO;
import com.openhearts.open_hearts.dto.MatchResponseDTO;
import com.openhearts.open_hearts.model.UserProfile;
import com.openhearts.open_hearts.repository.UserProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MatchingService {

    @Autowired
    private UserProfileRepository userProfileRepository;

    public List<MatchResponseDTO> findTopMatches(MatchRequestDTO requestUser) {
        List<UserProfile> allProfiles = userProfileRepository.findAll();

        List<MatchResponseDTO> scoredMatches = allProfiles.stream()
            .map(profile -> {
                double score = calculateMatchScore(requestUser, profile);
                return new MatchResponseDTO(profile, score);
            })
            .filter(match -> match.getMatchScore() > 0) // Filter out all non-matches
            .collect(Collectors.toList());

        scoredMatches.sort(Comparator.comparingDouble(MatchResponseDTO::getMatchScore).reversed());

        return scoredMatches.stream().limit(3).collect(Collectors.toList());
    }

    private double calculateMatchScore(MatchRequestDTO request, UserProfile candidate) {
        // Step 1: Eligibility Filter (deal-breaker)
        if (!isEligible(request, candidate)) {
            return 0.0;
        }
        
        // Step 2: Country Score
        // If countries match, score is 100. Otherwise, it's 0.
        boolean countryMatch = request.getCountry() != null && request.getCountry().equalsIgnoreCase(candidate.getCountry());
        
        // Final score is based only on the country match now.
        return countryMatch ? 100.0 : 0.0;
    }
    
    private boolean isEligible(MatchRequestDTO request, UserProfile candidate) {
        // This logic remains the same and is crucial.
        if (request.getSexualOrientation() == null || candidate.getSexualOrientation() == null) {
            return false;
        }
        boolean candidateIsInterested = candidate.getSexualOrientation().contains(request.getGenderIdentity());
        boolean requestIsInterested = request.getSexualOrientation().contains(candidate.getGenderIdentity());
        return candidateIsInterested && requestIsInterested;
    }
}