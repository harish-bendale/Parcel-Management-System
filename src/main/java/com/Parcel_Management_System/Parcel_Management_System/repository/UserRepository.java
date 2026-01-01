package com.Parcel_Management_System.Parcel_Management_System.repository;

import com.Parcel_Management_System.Parcel_Management_System.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    // Check if email already exists (registration validation)
    boolean existsByEmail(String email);

    // Check if mobile number already exists
    boolean existsByCountryCodeAndMobileNumber(String countryCode, String mobileNumber);

    // Fetch user by email (login / verification)
    Optional<User> findByEmail(String email);
}