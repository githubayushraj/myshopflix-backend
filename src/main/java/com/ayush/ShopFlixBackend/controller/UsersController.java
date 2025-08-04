// src/main/java/com/ayush/ShopFlixBackend/controller/UsersController.java
package com.ayush.ShopFlixBackend.controller;

import com.ayush.ShopFlixBackend.entity.Users;
import com.ayush.ShopFlixBackend.exception.ResourceNotFoundException;
import com.ayush.ShopFlixBackend.services.UsersServices;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(
        origins = {
                "http://localhost:5173",
                "https://myshopflix.in",
                "https://www.myshopflix.in"
        },
        allowCredentials = "true"
)public class UsersController {

    private final UsersServices userService;

    public UsersController(UsersServices userService) {
        this.userService = userService;
    }

    /**
     * Fetch user details by email.
     * Returns 404 if the user is not found.
     */
    @GetMapping("/{email}")
    public Users getUserProfile(@PathVariable String email) {
        return userService.getUserProfile(email)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with email: " + email
                ));
    }

    /**
     * Get total number of registered users.
     */
    @GetMapping("/totaluser")
    public int getTotalUserCount() {
        return userService.getTotalUserCount();
    }
}
