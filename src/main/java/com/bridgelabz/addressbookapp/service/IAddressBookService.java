package com.bridgelabz.addressbookapp.service;

/*
 * IAddressBookService.java
 *
 * Service interface for the Address Book Application.
 * Defines the contract for all business logic operations on
 * address book contact data. The Controller depends on this interface
 * rather than the concrete implementation, following the Dependency
 * Inversion Principle and enabling easier testing and extensibility.
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.model.AddressBook;
import java.util.List;

public interface IAddressBookService {

    // Retrieves all address book contacts from storage
    List<AddressBook> getAllAddressBook();

    // Retrieves an address book contact by its unique ID
    AddressBook getAddressBookById(long id);

    // Creates a new address book contact from the given DTO
    AddressBook createAddressBook(AddressBookDTO addressBookDTO);

    // Updates an existing address book contact by ID using data from the DTO
    AddressBook updateAddressBook(long id, AddressBookDTO addressBookDTO);

    // Deletes the address book contact for the given ID
    void deleteAddressBook(long id);
}
