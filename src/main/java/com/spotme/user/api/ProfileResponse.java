package com.spotme.user.api;

import com.spotme.spring.user.PrivacyAudience;
import com.spotme.spring.user.UserProfile;

import java.time.Instant;
import java.util.UUID;

public record ProfileResponse(
        UUID id,
        UUID accountId,
        String username,
        String displayName,
        String avatarUrl,
        String bio,
        UUID homeGymId,
        PrivacyAudience profileAudience,
        PrivacyAudience homeGymAudience,
        Instant createdAt,
        Instant updatedAt
) {
    public static ProfileResponse from(UserProfile profile) {
        return new ProfileResponse(
                profile.getId(), profile.getAccountId(), profile.getUsername(),
                profile.getDisplayName(), profile.getAvatarUrl(), profile.getBio(),
                profile.getHomeGymId(), profile.getProfileAudience(),
                profile.getHomeGymAudience(), profile.getCreatedAt(), profile.getUpdatedAt()
        );
    }
}
