package com.pniemirowko.cloud.property.validator;

import com.pniemirowko.cloud.property.repository.PropertyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PropertySecurityValidator {

    private final PropertyRepository propertyRepository;

    public boolean isOwner(String propertyId, Authentication authentication) {
        Jwt jwt = (Jwt) authentication.getPrincipal();
        String userId = jwt.getClaim("userId");

        return propertyRepository.existsByIdAndOwnerId(UUID.fromString(propertyId), userId);
    }
}
