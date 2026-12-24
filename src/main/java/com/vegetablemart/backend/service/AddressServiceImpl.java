package com.vegetablemart.backend.service;

import com.vegetablemart.backend.dto.address.AddressRequest;
import com.vegetablemart.backend.dto.address.AddressResponse;
import com.vegetablemart.backend.entity.Address;
import com.vegetablemart.backend.entity.User;
import com.vegetablemart.backend.exception.ResourceNotFoundException;
import com.vegetablemart.backend.repository.AddressRepository;
import com.vegetablemart.backend.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    @Override
    public AddressResponse addAddress(Long userId, AddressRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        Address address = Address.builder()
                .fullName(request.getFullName())
                .mobile(request.getMobile())
                .addressLine(request.getAddressLine())
                .city(request.getCity())
                .state(request.getState())
                .pincode(request.getPincode())
                .addressType(request.getAddressType())
                .user(user)
                .build();

        return mapToResponse(
                addressRepository.save(address)
        );
    }

    @Override
    public List<AddressResponse> getMyAddresses(Long userId) {

        return addressRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public AddressResponse getAddress(
            Long userId,
            Long addressId
    ) {

        Address address = addressRepository
                .findByIdAndUserId(addressId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"
                        )
                );

        return mapToResponse(address);
    }

    @Override
    public AddressResponse updateAddress(
            Long userId,
            Long addressId,
            AddressRequest request
    ) {

        Address address = addressRepository
                .findByIdAndUserId(addressId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"
                        )
                );

        address.setFullName(request.getFullName());
        address.setMobile(request.getMobile());
        address.setAddressLine(request.getAddressLine());
        address.setCity(request.getCity());
        address.setState(request.getState());
        address.setPincode(request.getPincode());
        address.setAddressType(request.getAddressType());

        return mapToResponse(
                addressRepository.save(address)
        );
    }

    @Override
    public void deleteAddress(
            Long userId,
            Long addressId
    ) {

        Address address = addressRepository
                .findByIdAndUserId(addressId, userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Address not found"
                        )
                );

        addressRepository.delete(address);
    }

    private AddressResponse mapToResponse(Address address) {

        return AddressResponse.builder()
                .id(address.getId())
                .fullName(address.getFullName())
                .mobile(address.getMobile())
                .addressLine(address.getAddressLine())
                .city(address.getCity())
                .state(address.getState())
                .pincode(address.getPincode())
                .addressType(address.getAddressType())
                .build();
    }
}