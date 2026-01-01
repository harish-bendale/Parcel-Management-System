package com.Parcel_Management_System.Parcel_Management_System.controller;

import com.Parcel_Management_System.Parcel_Management_System.dto.RegistrationRequest;
import com.Parcel_Management_System.Parcel_Management_System.model.User;
import com.Parcel_Management_System.Parcel_Management_System.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
@Validated
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ---------------- Register Customer ----------------
    @PostMapping("/register")
    public ResponseEntity<String> registerCustomer(
            @Valid @RequestBody RegistrationRequest request) {

        System.out.println("Data come in controller " + request);
        // Map DTO to Entity
        User user = User.builder()
                .customerName(request.getCustomerName())
                .email(request.getEmail())
                .countryCode(request.getCountryCode())
                .mobileNumber(request.getMobileNumber())
                .address(request.getAddress())
                .password(request.getPassword())
                .confirmPassword(request.getConfirmPassword())
                .preferences(request.getPreferences())
                .build();

        userService.registerUser(user);

        // Return success message
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Customer Registration successful");
    }
}
