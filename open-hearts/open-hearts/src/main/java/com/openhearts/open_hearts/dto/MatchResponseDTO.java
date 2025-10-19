package com.openhearts.open_hearts.dto;

import com.openhearts.open_hearts.model.UserProfile;
import lombok.Data;

@Data
public class MatchResponseDTO {
    
    private String name;
    private int age;
    private double height;
    private String country; // ADDED
    private String bio;
    private double matchScore;

    public MatchResponseDTO(UserProfile profile, double score) {
        this.name = profile.getName();
        this.age = profile.getAge();
        this.height = profile.getHeight();
        this.country = profile.getCountry(); // ADDED
        this.bio = profile.getBio();
        this.matchScore = score;
    }
}