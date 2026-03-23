package com.bridgelabz.addressbookapp.controller;

/*
 * AddressBookController.java - Section 1 UC1
 *
 * REST Controller for the Address Book Application.
 * Created as part of the initial project setup to verify the Spring Boot
 * application starts correctly and can serve REST requests from the
 * Address Book Frontend UI, replacing the JSONServer backend.
 * Every UC is in its own branch and merged to develop - GIT history
 * will be reviewed during code review.
 *
 * Base URL : http://localhost:8080/addressbookservice
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import com.bridgelabz.addressbookapp.dto.ResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/addressbookservice")
public class AddressBookController {

    // UC1: Health-check GET - confirms the Address Book Spring App is up and serving requests
    @GetMapping("/")
    public ResponseEntity<ResponseDTO> getAddressBookServiceStatus() {
        ResponseDTO responseDTO = new ResponseDTO(
            "Address Book Spring App is up and running!", "Service OK");
        return new ResponseEntity<>(responseDTO, HttpStatus.OK);
    }
}
