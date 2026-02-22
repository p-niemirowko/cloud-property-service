package com.pniemirowko.cloud.property.repository;

import com.pniemirowko.cloud.property.entity.PropertyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PropertyRepository extends JpaRepository<PropertyEntity, UUID> {

    boolean existsByIdAndOwnerId(UUID id, String ownerId);

    // todo add pagination
    List<PropertyEntity> findAllByOwnerId(String ownerId);
}
