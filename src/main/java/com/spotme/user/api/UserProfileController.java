package com.spotme.user.api;

import com.spotme.spring.api.BatchRequest;
import com.spotme.user.service.UserProfileService;
import jakarta.validation.Valid;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
public class UserProfileController {
    private final UserProfileService service;

    public UserProfileController(UserProfileService service) {
        this.service = service;
    }

    @GetMapping("/me")
    public ProfileResponse me(@AuthenticationPrincipal Jwt jwt) {
        return service.getForAccount(principalId(jwt));
    }

    @GetMapping("/{username}")
    public ProfileResponse get(@PathVariable String username) {
        return service.getByUsername(username);
    }

    @PatchMapping("/me")
    public ProfileResponse update(@AuthenticationPrincipal Jwt jwt,
                                  @Valid @RequestBody ProfileUpdateRequest request) {
        return service.update(principalId(jwt), request);
    }

    @PostMapping("/batch")
    public List<ProfileResponse> batch(@Valid @RequestBody BatchRequest request) {
        return service.getBatch(request.ids());
    }

    private UUID principalId(Jwt jwt) {
        Object value = jwt.getClaims().getOrDefault("uuid", jwt.getSubject());
        return UUID.fromString(value.toString());
    }
}
