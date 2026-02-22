package com.pniemirowko.cloud.property.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AddressDto {

    String city;
    String zipCode;
    String streetName;
    String streetNumber;
    String apartmentNumber;
}
