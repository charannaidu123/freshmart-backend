package com.vegetablemart.backend.service;

import com.vegetablemart.backend.dto.address.AddressRequest;
import com.vegetablemart.backend.dto.address.AddressResponse;

import java.util.List;

public interface AddressService {

    AddressResponse addAddress(Long userId, AddressRequest request);

    List<AddressResponse> getMyAddresses(Long userId);

    AddressResponse getAddress(Long userId, Long addressId);

    AddressResponse updateAddress(
            Long userId,
            Long addressId,
            AddressRequest request
    );

    void deleteAddress(Long userId, Long addressId);
}