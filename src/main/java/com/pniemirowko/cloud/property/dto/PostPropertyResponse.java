package com.pniemirowko.cloud.property.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class PostPropertyResponse {

    String id;
    String title;
    String description;
    Integer fixedPrice;
    String ownerId;
    AddressDto addressDto;
}
