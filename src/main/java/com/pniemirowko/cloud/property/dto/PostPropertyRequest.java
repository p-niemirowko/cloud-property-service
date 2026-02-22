package com.pniemirowko.cloud.property.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PostPropertyRequest {

    // todo add validation

    String title;
    String description;
    Integer fixedPrice;
    String ownerId;
    AddressDto address;
}
