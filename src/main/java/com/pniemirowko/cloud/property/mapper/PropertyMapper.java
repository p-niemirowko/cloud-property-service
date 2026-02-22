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
    GetPropertyDetailsResponse mapToGetDetailsResponse(PropertyEntity source, Long userId);

    PropertyEntity mapToEntity(@Valid PostPropertyRequest request, Long ownerId);

    void updateEntityFromDto(PutPropertyRequest source,
                             @MappingTarget PropertyEntity entity);

    Address mapToAddress(AddressDto dto);

    AddressDto mapToAddressDto(Address address);

    PostPropertyResponse mapToPostResponse(PropertyEntity entity);

    PutPropertyResponse mapToPutResponse(PropertyEntity updated);

    GetPropertyResponse mapToGetResponse(PropertyEntity entity);
}
