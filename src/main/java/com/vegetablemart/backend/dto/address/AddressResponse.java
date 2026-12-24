package com.vegetablemart.backend.dto.address;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressResponse {

    private Long id;
    private String fullName;
    private String mobile;
    private String addressLine;
    private String city;
    private String state;
    private String pincode;
    private String addressType;
}