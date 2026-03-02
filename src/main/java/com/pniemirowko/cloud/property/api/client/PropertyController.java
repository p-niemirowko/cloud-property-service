package com.pniemirowko.cloud.property.api.client;

import com.pniemirowko.cloud.property.dto.PostPropertyRequest;
import com.pniemirowko.cloud.property.dto.PutPropertyRequest;
import com.pniemirowko.cloud.property.service.PropertyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping(path = "client")
@RequiredArgsConstructor
public class PropertyController {

    private final PropertyService propertyService;

    @GetMapping("/{propertyId}")
    public ResponseEntity<?> getPropertyDetails(@PathVariable String propertyId,
                                                @AuthenticationPrincipal Jwt jwt) {
        String userId = jwt.getClaim("userId");
        log.info("Getting property details by: {}", userId);

        return ResponseEntity.of(propertyService.getPropertyDetails(propertyId, userId));
    }

    @PostMapping
    public ResponseEntity<?> createProperty(@RequestBody @Valid PostPropertyRequest request,
                                            @AuthenticationPrincipal Jwt jwt) {
        String userId = jwt.getClaim("userId");
        log.info("Creating property by: {}", userId);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(propertyService.createProperty(request, userId));
    }

    @PutMapping("/{propertyId}")
    public ResponseEntity<?> updateProperty(@PathVariable String propertyId,
                                            @RequestBody @Valid PutPropertyRequest request) {
        return ResponseEntity.ok(propertyService.updateProperty(propertyId, request));
    }

    @GetMapping("/my")
    public ResponseEntity<?> getMyProperties(
            @AuthenticationPrincipal Jwt jwt) {
        String userId = jwt.getClaim("userId");
        log.info("Getting properties under: {}", userId);

        return ResponseEntity.ok(propertyService.getMyProperties(userId));
    }

    @GetMapping
    public ResponseEntity<?> getAllProperties() {
        return ResponseEntity.ok(propertyService.getAllProperties());
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{propertyId}")
    public void deleteProperty(@PathVariable String propertyId,
                               @AuthenticationPrincipal Jwt jwt) {
        String userId = jwt.getClaim("userId");
        log.info("Deleting property under: {}", userId);

        propertyService.deleteProperty(propertyId, userId);
    }
}
