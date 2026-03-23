package com.bridgelabz.addressbookapp.service;

/*
 * AddressBookService.java - UC3
 *
 * Service Layer implementation for the Address Book Application.
 * In this use case the Service Layer now stores, updates and deletes
 * Address Book contact data in memory using an ArrayList with an
 * auto-incrementing ID counter. This provides full in-memory CRUD
 * functionality before database persistence is introduced using JPA.
 * All CURL calls - GET, GET by ID, POST, PUT, DELETE are fully tested.
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBook;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AddressBookService implements IAddressBookService {

    // In-memory list to store all address book contact records
    private final List<AddressBook> addressBookList = new ArrayList<>();

    // Auto-incrementing ID counter for assigning unique IDs to new contacts
    private final AtomicLong idCounter = new AtomicLong(1);

    // Returns all address book contacts stored in the in-memory list
    @Override
    public List<AddressBook> getAllAddressBook() {
        return addressBookList;
    }

    // Retrieves a single address book contact by ID from the in-memory list
    @Override
    public AddressBook getAddressBookById(long id) {
        return addressBookList.stream()
            .filter(contact -> contact.getId() == id)
            .findFirst()
            .orElse(null);
    }

    // Creates a new AddressBook contact from DTO, assigns an auto-incremented ID and stores it
    @Override
    public AddressBook createAddressBook(AddressBookDTO addressBookDTO) {
        AddressBook addressBook = new AddressBook(
            idCounter.getAndIncrement(),
            addressBookDTO.name,
            addressBookDTO.phoneNumber,
            addressBookDTO.address);
        addressBookList.add(addressBook);
        return addressBook;
    }

    // Updates an existing AddressBook contact in the list by ID using the given DTO data
    @Override
    public AddressBook updateAddressBook(long id, AddressBookDTO addressBookDTO) {
        AddressBook existing = getAddressBookById(id);
        if (existing != null) {
            existing.setName(addressBookDTO.name);
            existing.setPhoneNumber(addressBookDTO.phoneNumber);
            existing.setAddress(addressBookDTO.address);
        }
        return existing;
    }

    // Removes the AddressBook contact with the given ID from the in-memory list
    @Override
    public void deleteAddressBook(long id) {
        addressBookList.removeIf(contact -> contact.getId() == id);
    }
}
