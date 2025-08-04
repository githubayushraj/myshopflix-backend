package com.ayush.ShopFlixBackend.controller;

import com.ayush.ShopFlixBackend.entity.Address;
import com.ayush.ShopFlixBackend.entity.AddressType;
import com.ayush.ShopFlixBackend.entity.Users;
import com.ayush.ShopFlixBackend.exception.ResourceNotFoundException;
import com.ayush.ShopFlixBackend.services.AddressServices;
import com.ayush.ShopFlixBackend.services.UsersServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressServices addressService;
    private final UsersServices userService;

    public AddressController(AddressServices addressService, UsersServices userService) {
        this.addressService = addressService;
        this.userService = userService;
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveAddress(
            @RequestBody Address address,
            @RequestParam Long userId) {

        Users user = userService.getUserById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found for id: " + userId));

        address.setUser(user);
        String response = addressService.saveAddress(address);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}/{addressType}")
    public ResponseEntity<Address> getAddressByType(@PathVariable Long userId, @PathVariable AddressType addressType) {

        Users user = userService.getUserById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found for id: " + userId));

        Address address = addressService.getAddressByType(user, addressType)
                .orElseThrow(() -> new ResourceNotFoundException("No address found for user ID " + userId + " and type " + addressType));

        return ResponseEntity.ok(address);
    }

    @GetMapping("/{userId}/all")
    public ResponseEntity<List<Address>> getAllAddresses(@PathVariable Long userId) {

        Users user = userService.getUserById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found for id: " + userId));

        List<Address> addresses = addressService.getAllAddresses(user);
        return ResponseEntity.ok(addresses);
    }
}
