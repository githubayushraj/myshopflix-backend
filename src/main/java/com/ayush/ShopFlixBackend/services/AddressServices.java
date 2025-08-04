package com.ayush.ShopFlixBackend.services;

import com.ayush.ShopFlixBackend.repo.AddressRepo;
import com.ayush.ShopFlixBackend.entity.Address;
import com.ayush.ShopFlixBackend.entity.AddressType;
import com.ayush.ShopFlixBackend.entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AddressServices {

    @Autowired
    private AddressRepo addressRepository;

    /**
     * Saves or updates an address based on type (HOME, WORK, OTHER)
     */
    @Transactional
    public String saveAddress(Address address) {
        // If this new address is marked default, clear the default flag on all others
        if (address.isDefault()) {
            resetDefaultAddress(address.getUser());
        }

        // Persist the new address (will never update an existing one)
        addressRepository.save(address);
        return "Address saved successfully!";
    }


    /**
     * Fetches a single address by type (HOME, WORK, OTHER)
     */
    public Optional<Address> getAddressByType(Users user, AddressType addressType) {
        return addressRepository.findByUserAndAddressType(user, addressType);
    }

    /**
     * Fetches all addresses of a user (for displaying multiple WORK/OTHER addresses)
     */
    public List<Address> getAllAddresses(Users user) {
        return addressRepository.findByUser(user);
    }

    /**
     * Sets all addresses of a user to non-default before saving a new default address.
     */
    private void resetDefaultAddress(Users user) {
        List<Address> userAddresses = addressRepository.findByUser(user);
        boolean changed = false;
        for (Address addr : userAddresses) {
            if (addr.isDefault()) {
                addr.setDefault(false);
                changed = true;
            }
        }
        if (changed) {
            addressRepository.saveAll(userAddresses);
        }
    }


}
