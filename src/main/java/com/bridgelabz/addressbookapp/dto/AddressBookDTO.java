package com.bridgelabz.addressbookapp.dto;

/*
 * AddressBookDTO.java
 *
 * Data Transfer Object for the Address Book Application.
 * Carries contact data (name, phoneNumber and address) from the HTTP
 * POST and PUT request body into the application. Spring automatically
 * deserializes the incoming JSON payload into this object via @RequestBody
 * and Jackson. Kept simplistic as the layers are still being set up
 * and will be extended to a full-fledged object once all layers are ready.
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class AddressBookDTO {

    // Name of the contact - must not be blank
    @NotBlank(message = "Contact name cannot be blank")
    public String name;

    // Phone number of the contact - must not be blank
    @NotBlank(message = "Phone number cannot be blank")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
    public String phoneNumber;

    // Address of the contact - must not be blank
    @NotBlank(message = "Address cannot be blank")
    public String address;

    // Default no-args constructor required by Jackson for JSON deserialization
    public AddressBookDTO() {
    }

    // Parameterised constructor to create a DTO with all contact fields
    public AddressBookDTO(String name, String phoneNumber, String address) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }
}
