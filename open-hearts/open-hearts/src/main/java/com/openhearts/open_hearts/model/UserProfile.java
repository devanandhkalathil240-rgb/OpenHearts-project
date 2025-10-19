package com.openhearts.open_hearts.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
@Table(name = "user_profiles")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int age;
    private double height;
    private String country; // ADDED

    // Identity & Orientation
    private String genderIdentity;
    
    @ElementCollection
    private List<String> sexualOrientation;
    
    @Column(length = 1024)
    private String bio;
}