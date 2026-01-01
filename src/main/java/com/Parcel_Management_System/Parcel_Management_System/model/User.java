package com.Parcel_Management_System.Parcel_Management_System.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity

@Table(name = "users")
@Data
@Builder
public class User {

    // ---------------- Primary Key ----------------

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // ---------------- Personal Information ----------------

    @NotBlank(message = "Customer name is required")
    @Size(max = 50, message = "Customer name must not exceed 50 characters")
    @Pattern(
            regexp = "^[A-Za-z ]+$",
            message = "Customer name can contain only alphabets and spaces"
    )
    @Column(name = "customer_name", nullable = false, length = 50)
    private String customerName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Country code is required")
    @Pattern(
            regexp = "^\\+[0-9]{1,4}$",
            message = "Invalid country code"
    )
    @Column(name = "country_code", nullable = false, length = 5)
    private String countryCode;

    @NotBlank(message = "Mobile number is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Mobile number must be exactly 10 digits"
    )
    @Column(name = "mobile_number", nullable = false, length = 10)
    private String mobileNumber;

    @NotBlank(message = "Address is required")
    @Size(max = 250, message = "Address must not exceed 250 characters")
    @Column(nullable = false, length = 250)
    private String address;

    // ---------------- Password ----------------

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 60) // hashed password support
    @Column(nullable = false)
    private String password;

    /**
     * Used only for validation, not persisted
     */
    @Transient
    private String confirmPassword;

    // ---------------- Preferences ----------------

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "user_preferences",
            joinColumns = @JoinColumn(name = "user_id")
    )
    @Column(name = "preference")
    private List<String> preferences;

    // ---------------- Constructors ----------------


    public User() {}

    public User(UUID id, String customerName, String email, String countryCode, String mobileNumber, String address, String password, String confirmPassword, List<String> preferences) {
        this.id = id;
        this.customerName = customerName;
        this.email = email;
        this.countryCode = countryCode;
        this.mobileNumber = mobileNumber;
        this.address = address;
        this.password = password;
        this.confirmPassword = confirmPassword;
        this.preferences = preferences;
    }


    // ---------------- Getters ----------------

    public UUID getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getAddress() {
        return address;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public String getPassword() {
        return password;
    }

    public List<String> getPreferences() {
        return preferences;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setPreferences(List<String> preferences) {
        this.preferences = preferences;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }


    public static UserBuilder builder() { return new UserBuilder(); }

    public static class UserBuilder {
        private UUID id;
        private String customerName;
        private String email;
        private String countryCode;
        private String mobileNumber;
        private String address;
        private String password;
        private String confirmPassword;
        private List<String> preferences;

        public UserBuilder id(UUID id) { this.id = id; return this; }
        public UserBuilder customerName(String customerName) { this.customerName = customerName; return this; }
        public UserBuilder email(String email) { this.email = email; return this; }
        public UserBuilder countryCode(String countryCode) { this.countryCode = countryCode; return this; }
        public UserBuilder mobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; return this; }
        public UserBuilder address(String address) { this.address = address; return this; }
        public UserBuilder password(String password) { this.password = password; return this; }
        public UserBuilder confirmPassword(String confirmPassword) { this.confirmPassword = confirmPassword; return this; }
        public UserBuilder preferences(List<String> preferences) { this.preferences = preferences; return this; }

        public User build() {
            return new User(id, customerName, email, countryCode, mobileNumber,
                    address, password, confirmPassword, preferences);
        }
    }

}
