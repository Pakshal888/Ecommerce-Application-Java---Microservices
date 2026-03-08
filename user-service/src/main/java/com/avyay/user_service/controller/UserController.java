package com.avyay.user_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.avyay.user_service.dto.UserRequest;
import com.avyay.user_service.dto.UserResponse;
import com.avyay.user_service.security.CustomUserDetailsService;
import com.avyay.user_service.services.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private CustomUserDetailsService userDetailsService;


    // Get all users
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")   // changed for testing
    public List<UserResponse> getAll() {
        return userService.getAll();
    }


    // Get user by ID
    @GetMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse getByUserId(@PathVariable Long userId) {
        return userService.getByUserId(userId);
    }


    // Search user
    @GetMapping("/search/{keywords}")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse searchUser(@PathVariable String keywords) {
        return userService.searchUser(keywords);
    }


    // Update user
    @PutMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('ADMIN')")
    public void updateUserById(@PathVariable Long userId,
                               @RequestBody UserRequest userRequest) {
        userService.updateUserById(userId, userRequest);
    }


    // Delete user
    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
    }


    // Find username by userId
    @GetMapping("/{userId}/username")
    @ResponseStatus(HttpStatus.OK)
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<String> findUsernameById(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.findUsernameById(userId));
    }


    // Load user details by username
    @GetMapping("/username/{username}")
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public ResponseEntity<UserDetails> getUserDetailsByUsername(@PathVariable String username) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        return ResponseEntity.ok(userDetails);
    }
}