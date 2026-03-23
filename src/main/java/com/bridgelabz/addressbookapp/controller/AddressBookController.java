package com.bridgelabz.addressbookapp.controller;

/*
 * AddressBookController.java - Section 2 UC1
 *
 * REST Controller for the Address Book Application.
 * In this UC the Controller directly creates the AddressBook Model
 * from the incoming AddressBookDTO and returns it wrapped in ResponseEntity.
 * This demonstrates the DTO-to-Model conversion pattern before the
 * Service Layer is introduced in the next use case.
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
import jakarta.validation.Valid;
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

@RestController
@RequestMapping("/addressbookservice")
public class AddressBookController {

    // UC1: GET all - returns service status confirming DTO and Model are introduced
    @GetMapping("/")
    public ResponseEntity<ResponseDTO> getAddressBookServiceStatus() {
        ResponseDTO responseDTO = new ResponseDTO(
            "Address Book Spring App is up - DTO and Model introduced!", "Service OK");
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    // UC1: GET by ID - creates and returns an AddressBook Model for the given ID
    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getAddressBookById(@PathVariable long id) {
        AddressBook addressBook = new AddressBook(id, "Sample Contact", "9876543210", "Bangalore");
        ResponseDTO responseDTO = new ResponseDTO(
            "Get Address Book contact for id: " + id, addressBook);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    // UC1: POST - maps AddressBookDTO to AddressBook Model and returns the Model
    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createAddressBook(
            @Valid @RequestBody AddressBookDTO addressBookDTO) {
        AddressBook addressBook = new AddressBook(
            0, addressBookDTO.name, addressBookDTO.phoneNumber, addressBookDTO.address);
        ResponseDTO responseDTO = new ResponseDTO(
            "Created Address Book contact successfully!", addressBook);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    // UC1: PUT - maps AddressBookDTO to AddressBook Model and returns the updated Model
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> updateAddressBook(
            @PathVariable long id, @Valid @RequestBody AddressBookDTO addressBookDTO) {
        AddressBook addressBook = new AddressBook(
            id, addressBookDTO.name, addressBookDTO.phoneNumber, addressBookDTO.address);
        ResponseDTO responseDTO = new ResponseDTO(
            "Updated Address Book contact for id: " + id, addressBook);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    // UC1: DELETE - returns confirmation of deletion for the given contact ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> deleteAddressBook(@PathVariable long id) {
        ResponseDTO responseDTO = new ResponseDTO(
            "Deleted Address Book contact for id: " + id, "Delete Successful");
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}
