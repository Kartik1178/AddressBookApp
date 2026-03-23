package com.bridgelabz.addressbookapp.controller;

/*
 * AddressBookController.java - Section 2 UC2
 *
 * REST Controller for the Address Book Application.
 * The Service Layer is now introduced and injected into the Controller
 * via @Autowired Dependency Injection. The Controller delegates all
 * business logic to the Service Layer and no longer creates Model
 * objects directly - that is now the job of the Service Layer as per
 * proper layered architecture.
 *
 * Base URL : http://localhost:8080/addressbookservice
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import com.bridgelabz.addressbookapp.dto.AddressBookDTO;
import com.bridgelabz.addressbookapp.dto.ResponseDTO;
import com.bridgelabz.addressbookapp.model.AddressBook;
import com.bridgelabz.addressbookapp.service.IAddressBookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/addressbookservice")
public class AddressBookController {

    // Service layer injected via @Autowired for Dependency Injection
    @Autowired
    private IAddressBookService addressBookService;

    // UC2: GET all - delegates to Service Layer, confirms Service Layer is wired
    @GetMapping("/")
    public ResponseEntity<ResponseDTO> getAllAddressBook() {
        List<AddressBook> addressBookList = addressBookService.getAllAddressBook();
        ResponseDTO responseDTO = new ResponseDTO(
            "Address Book Spring App is up - Service Layer introduced!", addressBookList);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    // UC2: GET by ID - delegates to Service Layer to retrieve contact by ID
    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getAddressBookById(@PathVariable long id) {
        AddressBook addressBook = addressBookService.getAddressBookById(id);
        ResponseDTO responseDTO = new ResponseDTO(
            "Get Address Book contact for id: " + id, addressBook);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    // UC2: POST - delegates to Service Layer to create a new address book contact
    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createAddressBook(
            @Valid @RequestBody AddressBookDTO addressBookDTO) {
        AddressBook addressBook = addressBookService.createAddressBook(addressBookDTO);
        ResponseDTO responseDTO = new ResponseDTO(
            "Created Address Book contact successfully!", addressBook);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    // UC2: PUT - delegates to Service Layer to update an existing address book contact
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> updateAddressBook(
            @PathVariable long id, @Valid @RequestBody AddressBookDTO addressBookDTO) {
        AddressBook addressBook = addressBookService.updateAddressBook(id, addressBookDTO);
        ResponseDTO responseDTO = new ResponseDTO(
            "Updated Address Book contact for id: " + id, addressBook);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    // UC2: DELETE - delegates to Service Layer to delete the address book contact
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> deleteAddressBook(@PathVariable long id) {
        addressBookService.deleteAddressBook(id);
        ResponseDTO responseDTO = new ResponseDTO(
            "Deleted Address Book contact for id: " + id, "Delete Successful");
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}
