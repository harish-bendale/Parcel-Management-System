package com.Parcel_Management_System.Parcel_Management_System.service;

import com.Parcel_Management_System.Parcel_Management_System.model.User;
import com.Parcel_Management_System.Parcel_Management_System.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        if (userRepository.existsByCountryCodeAndMobileNumber(
                user.getCountryCode(),
                user.getMobileNumber())) {
            throw new IllegalArgumentException("Mobile number already registered");
        }

        if (!user.getPassword().equals(user.getConfirmPassword())) {
            throw new IllegalArgumentException("Password and Confirm Password do not match");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setConfirmPassword(null);

        return userRepository.save(user);
    }
}