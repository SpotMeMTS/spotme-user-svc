package com.spotme.user.service;

import com.spotme.user.api.ProfileResponse;
import com.spotme.user.api.ProfileUpdateRequest;
import com.spotme.user.repository.UserProfileRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class UserProfileService {
    private final UserProfileRepository repository;

    public UserProfileService(UserProfileRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public ProfileResponse getForAccount(UUID accountId) {
        return repository.findByAccount_Id(accountId)
                .map(ProfileResponse::from)
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));
    }

    @Transactional(readOnly = true)
    public ProfileResponse getByUsername(String username) {
        return repository.findByUsername(username)
                .map(ProfileResponse::from)
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));
    }

    @Transactional(readOnly = true)
    public List<ProfileResponse> getBatch(List<UUID> accountIds) {
        return repository.findByAccount_IdIn(accountIds).stream()
                .map(ProfileResponse::from)
                .toList();
    }

    @Transactional
    public ProfileResponse update(UUID accountId, ProfileUpdateRequest request) {
        var profile = repository.findByAccount_Id(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Profile not found"));
        profile.update(
                request.displayName(), request.avatarUrl(), request.bio(),
                request.homeGymId(), request.profileAudience(),
                request.homeGymAudience()
        );
        return ProfileResponse.from(repository.save(profile));
    }
}
