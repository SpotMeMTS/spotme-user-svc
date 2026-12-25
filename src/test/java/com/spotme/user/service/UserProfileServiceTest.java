package com.spotme.user.service;

import com.spotme.spring.user.Role;
import com.spotme.spring.user.UserAccount;
import com.spotme.spring.user.UserProfile;
import com.spotme.user.api.ProfileUpdateRequest;
import com.spotme.user.repository.UserProfileRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(UserProfileService.class)
@ActiveProfiles("test")
class UserProfileServiceTest {
    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private UserProfileRepository repository;

    @Autowired
    private UserProfileService service;

    @Test
    void updatesProfileAndPreservesAccountIdentity() {
        UserAccount account = entityManager.persistAndFlush(new UserAccount(
                "alexm", "alex@example.com", "Alex", "Morgan", "hash", Role.USER
        ));
        UserProfile profile = entityManager.persistAndFlush(
                UserProfile.forRegistration(account, "Alex Morgan")
        );

        service.update(
                account.getId(),
                new ProfileUpdateRequest("Alex M.", null, "New bio", null, null, null)
        );

        var updated = repository.findById(profile.getId()).orElseThrow();
        assertThat(updated.getAccountId()).isEqualTo(account.getId());
        assertThat(updated.getDisplayName()).isEqualTo("Alex M.");
        assertThat(updated.getBio()).isEqualTo("New bio");
    }
}
