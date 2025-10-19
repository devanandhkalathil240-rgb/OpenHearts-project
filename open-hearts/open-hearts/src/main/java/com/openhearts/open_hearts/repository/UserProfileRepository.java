package com.openhearts.open_hearts.repository;

import com.openhearts.open_hearts.model.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, Long> {
    // That's it!
    // By extending JpaRepository, Spring automatically gives us methods
    // like save(), findAll(), findById(), delete(), etc.
    // We don't have to write any database code here.
}