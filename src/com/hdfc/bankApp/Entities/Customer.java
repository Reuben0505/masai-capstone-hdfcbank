package com.hdfc.bankApp.Entities;

import java.time.LocalDate;
import java.util.regex.Pattern;

public class Customer {
    private String customerId;
    private String name;
    private String email;
    private String mobile;
    private LocalDate dateOfBirth;

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
    private static final String MOBILE_REGEX = "^[6-9]\\d{9}$";

    public Customer(String customerId, String name, String email, String mobile, LocalDate dateOfBirth) {
        this.customerId = customerId;
        this.name = name;
        setEmail(email);
        setMobile(mobile);
        this.dateOfBirth = dateOfBirth;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }

    public void setEmail(String email) {
        if (!Pattern.matches(EMAIL_REGEX, email)) throw new IllegalArgumentException("Invalid E-Mail ID entered : " + email);
        this.email = email;
    }

    public void setMobile(String mobile) {
        if (!Pattern.matches(MOBILE_REGEX, mobile)) throw new IllegalArgumentException("Invalid Mobile Number Entered : " + mobile);
        this.mobile = mobile;
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId + " | Customer Name: " + " | Customer Email: " + email +" | Customer ContactNo: " + mobile +" | Customer DOB: " + dateOfBirth;
    }
}
