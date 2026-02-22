package com.pniemirowko.cloud.property.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

@Embeddable
@Getter
@AllArgsConstructor
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Address {

    private String city;
    private String zipCode;
    private String streetName;
    private String streetNumber;
    private String apartmentNumber;
}
