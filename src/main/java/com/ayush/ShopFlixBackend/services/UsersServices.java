package com.ayush.ShopFlixBackend.services;

import com.ayush.ShopFlixBackend.repo.usersRepo;
import com.ayush.ShopFlixBackend.entity.Users;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsersServices {

    private final usersRepo repo;
    private final PasswordEncoder passwordEncoder; // Inject PasswordEncoder

    public UsersServices(usersRepo repo, PasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public Users saveUser(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword())); // Encrypt password
        return repo.save(user);
    }

    public Optional<Users> getUserById(Long userId){
        return repo.findById(userId);
    }

    public Users getUserByEmail(String email){
        return repo.findByEmail(email);
    }

    public Optional<Users> getUserProfile(String email) {
        return Optional.ofNullable(repo.findByEmail(email));
    }


    public int getTotalUserCount(){
        return  (int) repo.count();
    }
}
