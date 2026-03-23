package com.bridgelabz.addressbookapp.service;

/*
 * AddressBookService.java - UC2
 *
 * Service Layer implementation for the Address Book Application.
 * Annotated with @Service so Spring manages it as a bean and injects
 * it into the Controller via @Autowired Dependency Injection.
 * In UC2 the service creates and returns Model objects directly
 * without storing them - in-memory storage will be added in UC3.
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

@Service
public class AddressBookService implements IAddressBookService {

    // Returns an empty list - storage not yet implemented in UC2
    @Override
    public List<AddressBook> getAllAddressBook() {
        return new ArrayList<>();
    }

    // Retrieves and returns a sample AddressBook Model for the given contact ID
    @Override
    public AddressBook getAddressBookById(long id) {
        return new AddressBook(id, "Sample Contact", "9876543210", "Bangalore");
    }

    // Creates a new AddressBook Model from the given DTO and returns it without storing
    @Override
    public AddressBook createAddressBook(AddressBookDTO addressBookDTO) {
        return new AddressBook(0, addressBookDTO.name, addressBookDTO.phoneNumber, addressBookDTO.address);
    }

    // Updates and returns an AddressBook Model for the given ID using DTO data without storing
    @Override
    public AddressBook updateAddressBook(long id, AddressBookDTO addressBookDTO) {
        return new AddressBook(id, addressBookDTO.name, addressBookDTO.phoneNumber, addressBookDTO.address);
    }

    // Deletes the address book contact - currently a no-op placeholder for UC2
    @Override
    public void deleteAddressBook(long id) {
    }
}
