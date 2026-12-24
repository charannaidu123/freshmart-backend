package com.vegetablemart.backend.controller;

import com.vegetablemart.backend.dto.address.AddressRequest;
import com.vegetablemart.backend.dto.address.AddressResponse;
import com.vegetablemart.backend.service.AddressService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public ResponseEntity<AddressResponse> addAddress(
            @RequestParam Long userId,
            @Valid @RequestBody AddressRequest request
    ) {

        return ResponseEntity.ok(
                addressService.addAddress(userId, request)
        );
    }

    @GetMapping
    public ResponseEntity<List<AddressResponse>> getMyAddresses(
            @RequestParam Long userId
    ) {

        return ResponseEntity.ok(
                addressService.getMyAddresses(userId)
        );
    }

    @GetMapping("/{addressId}")
    public ResponseEntity<AddressResponse> getAddress(
            @RequestParam Long userId,
            @PathVariable Long addressId
    ) {

        return ResponseEntity.ok(
                addressService.getAddress(userId, addressId)
        );
    }

    @PutMapping("/{addressId}")
    public ResponseEntity<AddressResponse> updateAddress(
            @RequestParam Long userId,
            @PathVariable Long addressId,
            @Valid @RequestBody AddressRequest request
    ) {

        return ResponseEntity.ok(
                addressService.updateAddress(
                        userId,
                        addressId,
                        request
                )
        );
    }

    @DeleteMapping("/{addressId}")
    public ResponseEntity<String> deleteAddress(
            @RequestParam Long userId,
            @PathVariable Long addressId
    ) {

        addressService.deleteAddress(userId, addressId);

        return ResponseEntity.ok(
                "Address deleted successfully"
        );
    }
}