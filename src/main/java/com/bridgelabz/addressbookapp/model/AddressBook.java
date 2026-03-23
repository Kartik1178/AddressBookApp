package com.bridgelabz.addressbookapp.model;

/*
 * AddressBook.java
 *
 * Model class representing the Address Book contact entity.
 * This is the core domain object of the application that holds
 * contact data including id, name, phoneNumber and address.
 * Kept simplistic as layers are still being set up. Will evolve
 * into a full JPA entity for database persistence in subsequent use cases.
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

public class AddressBook {

    // Unique identifier for the address book contact
    private long id;

    // Name of the contact
    private String name;

    // Phone number of the contact
    private String phoneNumber;

    // Address of the contact
    private String address;

    // Default no-args constructor
    public AddressBook() {
    }

    // Parameterised constructor to create an AddressBook contact with all fields
    public AddressBook(long id, String name, String phoneNumber, String address) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    // Returns the unique ID of the contact
    public long getId() {
        return id;
    }

    // Sets the unique ID of the contact
    public void setId(long id) {
        this.id = id;
    }

    // Returns the name of the contact
    public String getName() {
        return name;
    }

    // Sets the name of the contact
    public void setName(String name) {
        this.name = name;
    }

    // Returns the phone number of the contact
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // Sets the phone number of the contact
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Returns the address of the contact
    public String getAddress() {
        return address;
    }

    // Sets the address of the contact
    public void setAddress(String address) {
        this.address = address;
    }
}
