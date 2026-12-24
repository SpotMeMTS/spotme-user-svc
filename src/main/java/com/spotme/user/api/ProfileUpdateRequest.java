package com.spotme.user.api;

import com.spotme.spring.user.PrivacyAudience;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record ProfileUpdateRequest(
        @Size(min = 2, max = 80) String displayName,
        @Size(max = 2048) String avatarUrl,
        @Size(max = 2000) String bio,
        UUID homeGymId,
        PrivacyAudience profileAudience,
        PrivacyAudience homeGymAudience
) {
}
