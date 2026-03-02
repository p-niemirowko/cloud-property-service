package com.pniemirowko.cloud.property.service;

import com.pniemirowko.cloud.property.dto.*;
import com.pniemirowko.cloud.property.entity.PropertyEntity;
import com.pniemirowko.cloud.property.mapper.PropertyMapper;
import com.pniemirowko.cloud.property.repository.PropertyRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final PropertyMapper propertyMapper;

    @Transactional(readOnly = true)
    public Optional<GetPropertyDetailsResponse> getPropertyDetails(String propertyId, String userId) {
        return propertyRepository.findById(UUID.fromString(propertyId))
                .map(property -> propertyMapper.mapToGetDetailsResponse(property, userId));
    }

    // todo check if user is owner (only owner can add property)
    @Transactional
    public PostPropertyResponse createProperty(@Valid PostPropertyRequest request, String userId) {
        PropertyEntity entity = propertyMapper.mapToEntity(request, userId);
        propertyRepository.save(entity);
        return propertyMapper.mapToPostResponse(entity);
    }

    @PreAuthorize(value = "@propertySecurityValidator.isOwner(#propertyId, authentication)")
    @Transactional
    public PutPropertyResponse updateProperty(String propertyId, PutPropertyRequest request) {
        PropertyEntity entity = propertyRepository.findById(UUID.fromString(propertyId))
                .orElseThrow(RuntimeException::new); // todo add exception handling for http statuses
        propertyMapper.updateEntityFromDto(request, entity);

        propertyRepository.save(entity);

        return propertyMapper.mapToPutResponse(entity);
    }

    @PreAuthorize(value = "@propertySecurityValidator.isOwner(#userId, authentication)")
    @Transactional
    public void deleteProperty(String propertyId, String userId) {
        propertyRepository.deleteById(UUID.fromString(propertyId));
    }

    // todo add pagination
    @Transactional(readOnly = true)
    public List<GetPropertyResponse> getMyProperties(String userId) {

        return propertyRepository.findAllByOwnerId(userId)
                .stream()
                .map(propertyMapper::mapToGetResponse)
                .toList();
    }

    // todo add pagination
    @Transactional(readOnly = true)
    public List<GetPropertyResponse> getAllProperties() {

        return propertyRepository.findAll()
                .stream()
                .map(propertyMapper::mapToGetResponse)
                .toList();
    }
}
