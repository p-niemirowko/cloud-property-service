package com.pniemirowko.cloud.property.dto;

import lombok.*;

@Getter
@Builder
public class GetPropertyDetailsResponse {

    private String id;
    private String title;
    private String description;
    private Integer fixedPrice;
    private Boolean owner;
    private AddressDto addressDto;
}
