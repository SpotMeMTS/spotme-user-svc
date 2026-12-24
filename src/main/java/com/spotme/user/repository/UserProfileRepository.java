package com.spotme.user.repository;

import com.spotme.spring.user.UserProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserProfileRepository extends JpaRepository<UserProfile, UUID> {
    Optional<UserProfile> findByAccount_Id(UUID accountId);

    Optional<UserProfile> findByUsername(String username);

    List<UserProfile> findByAccount_IdIn(Collection<UUID> accountIds);
}
