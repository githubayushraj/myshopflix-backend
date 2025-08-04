package com.ayush.ShopFlixBackend.repo;

import com.ayush.ShopFlixBackend.entity.Address;
import com.ayush.ShopFlixBackend.entity.AddressType;
import com.ayush.ShopFlixBackend.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AddressRepo extends JpaRepository<Address,Long> {
    Optional<Address> findByUserAndAddressType(Users user, AddressType addressType);

    // Find all addresses of a user (for WORK or OTHER, multiple allowed)
    List<Address> findByUser(Users user);
}
