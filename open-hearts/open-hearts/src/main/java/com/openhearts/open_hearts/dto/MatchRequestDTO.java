package com.openhearts.open_hearts.dto;

import lombok.Data;
import java.util.List;
// The "import java.util.Map;" line has been removed.

@Data
public class MatchRequestDTO {
    
    private String name;
    private int age;
    private double height;
    private String country;
    private String genderIdentity;
    private List<String> sexualOrientation;
    private String bio;
}