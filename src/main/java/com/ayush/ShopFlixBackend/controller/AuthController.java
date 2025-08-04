package com.ayush.ShopFlixBackend.controller;

import com.ayush.ShopFlixBackend.repo.usersRepo;
import com.ayush.ShopFlixBackend.entity.Users;
import com.ayush.ShopFlixBackend.model.AuthenticationRequest;
import com.ayush.ShopFlixBackend.model.AuthenticationResponse;
import com.ayush.ShopFlixBackend.security.JwtHelper;
import com.ayush.ShopFlixBackend.services.UsersServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final usersRepo usersRepo;
    private final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtHelper jwtHelper;

    @Autowired
    private UsersServices services;

    @Autowired
    private PasswordEncoder passwordEncoder;



    public AuthController(usersRepo usersRepo) {
        this.usersRepo = usersRepo;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody AuthenticationRequest request) {
        doAuthenticate(request.getEmail(), request.getPassword());
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtHelper.generateToken(userDetails);
        AuthenticationResponse response = AuthenticationResponse.builder()
                .jwtToken(token)
                .username(userDetails.getUsername())
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/signup")
    public ResponseEntity<Users> usersCreate(@RequestBody Users user) {
        Users savedUser = services.saveUser(user);
        return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
    }

    private void doAuthenticate(String email, String password) {
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(email, password);
        authenticationManager.authenticate(authToken);
    }
}

