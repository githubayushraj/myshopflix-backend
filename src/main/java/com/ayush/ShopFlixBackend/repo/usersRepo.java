package com.ayush.ShopFlixBackend.repo;

import com.ayush.ShopFlixBackend.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface usersRepo extends JpaRepository<Users,Long> {

    long count();

    Users findByEmail(String email); // custom

    Optional<Users> findById(Long userId);
}
