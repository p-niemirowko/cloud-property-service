package com.pniemirowko.cloud.property.dto;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

@Data
@Builder
public class GetPropertyResponse {

    String id;
    String title;
    Integer fixedPrice;
}
