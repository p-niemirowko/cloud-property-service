package com.pniemirowko.cloud.property.mapper;

import com.pniemirowko.cloud.property.dto.*;
import com.pniemirowko.cloud.property.entity.Address;
import com.pniemirowko.cloud.property.entity.PropertyEntity;
import jakarta.validation.Valid;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface PropertyMapper {

    @Mapping(target = "owner",
            expression = "java(source.getOwnerId().equals(userId))")
    GetPropertyDetailsResponse mapToGetDetailsResponse(PropertyEntity source, String userId);

    Address mapToAddress(AddressDto dto);

    AddressDto mapToAddressDto(Address address);

    @Mapping(target = "ownerId", source = "ownerId")
    PropertyEntity mapToEntity(@Valid PostPropertyRequest request, String ownerId);

    void updateEntityFromDto(PutPropertyRequest source,
                             @MappingTarget PropertyEntity entity);

    PostPropertyResponse mapToPostResponse(PropertyEntity entity);

    PutPropertyResponse mapToPutResponse(PropertyEntity updated);

    GetPropertyResponse mapToGetResponse(PropertyEntity entity);
}
