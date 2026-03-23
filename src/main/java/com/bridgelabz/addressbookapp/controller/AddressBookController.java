package com.bridgelabz.addressbookapp.controller;

/*
 * AddressBookController.java - Section 1 UC2
 *
 * REST Controller for the Address Book Application.
 * Demonstrates all HTTP methods - GET, GET by ID, POST, PUT and DELETE.
 * MySQL datasource properties are configured in application.properties.
 * Uses ResponseEntity to return JSON responses for all endpoints.
 * At this stage data is returned inline to establish REST connectivity
 * and verify data is correctly transmitted in each REST call.
 *
 * Base URL : http://localhost:8080/addressbookservice
 *
 * CURL Commands:
 *   GET ALL : curl localhost:8080/addressbookservice/ -w "\n"
 *   GET ID  : curl localhost:8080/addressbookservice/get/1 -w "\n"
 *   POST    : curl -X POST -H "Content-Type: application/json" -d "{\"name\":\"John\",\"phoneNumber\":\"9876543210\",\"address\":\"Bangalore\"}" http://localhost:8080/addressbookservice/create -w "\n"
 *   PUT     : curl -X PUT -H "Content-Type: application/json" -d "{\"name\":\"John\",\"phoneNumber\":\"9876543210\",\"address\":\"Mumbai\"}" http://localhost:8080/addressbookservice/update/1 -w "\n"
 *   DELETE  : curl -X DELETE localhost:8080/addressbookservice/delete/1 -w "\n"
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import com.bridgelabz.addressbookapp.dto.ResponseDTO;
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
import java.util.Map;

@RestController
@RequestMapping("/addressbookservice")
public class AddressBookController {

    // UC2: GET all - confirms service status with MySQL properties configured
    @GetMapping("/")
    public ResponseEntity<ResponseDTO> getAddressBookServiceStatus() {
        ResponseDTO responseDTO = new ResponseDTO(
            "Address Book Spring App is up - MySQL properties configured!", "Service OK");
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    // UC2: GET by ID - retrieves address book contact data for the given ID
    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseDTO> getAddressBookById(@PathVariable long id) {
        ResponseDTO responseDTO = new ResponseDTO(
            "Get Address Book contact for id: " + id, "Contact Data for ID " + id);
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    // UC2: POST - creates a new address book contact using data from the JSON request body
    @PostMapping("/create")
    public ResponseEntity<ResponseDTO> createAddressBook(@RequestBody Map<String, Object> body) {
        ResponseDTO responseDTO = new ResponseDTO(
            "Created Address Book contact successfully!",
            "Name: " + body.get("name") + ", Phone: " + body.get("phoneNumber") + ", Address: " + body.get("address"));
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    // UC2: PUT - updates an existing address book contact by ID using JSON request body
    @PutMapping("/update/{id}")
    public ResponseEntity<ResponseDTO> updateAddressBook(
            @PathVariable long id, @RequestBody Map<String, Object> body) {
        ResponseDTO responseDTO = new ResponseDTO(
            "Updated Address Book contact for id: " + id,
            "Name: " + body.get("name") + ", Phone: " + body.get("phoneNumber") + ", Address: " + body.get("address"));
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }

    // UC2: DELETE - removes the address book contact for the given ID
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ResponseDTO> deleteAddressBook(@PathVariable long id) {
        ResponseDTO responseDTO = new ResponseDTO(
            "Deleted Address Book contact for id: " + id, "Delete Successful");
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}
