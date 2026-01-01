package com.Parcel_Management_System.Parcel_Management_System.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class RegistrationRequest {

    // Personal Information
    @NotBlank(message = "Customer name is required")
    @Size(max = 50)
    @Pattern(regexp = "^[A-Za-z ]+$")
    private String customerName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Country code is required")
    @Pattern(regexp = "^\\+[0-9]{1,4}$")
    private String countryCode;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[0-9]{10}$")
    private String mobileNumber;

    @NotBlank(message = "Address is required")
    @Size(max = 250)
    private String address;

    // Password
    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 30)
    private String password;

    @NotBlank(message = "Confirm password is required")
    @Size(max = 30)
    private String confirmPassword;

    // Preferences (Optional)
    private List<String> preferences;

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

    public String getPassword() {
        return password;
    }

    public String getAddress() {
        return address;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public List<String> getPreferences() {
        return preferences;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public void setPreferences(List<String> preferences) {
        this.preferences = preferences;
    }


}