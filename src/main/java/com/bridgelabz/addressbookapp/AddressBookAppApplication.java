package com.bridgelabz.addressbookapp;

/*
 * AddressBookAppApplication.java
 *
 * Main entry point for the Address Book Spring Boot Application.
 * This application serves as the backend for the Address Book UI,
 * replacing the JSONServer with a full Spring Boot REST API.
 * It supports all CRUD operations on address book data.
 *
 * The application is structured in layers:
 *   - Controller  : Handles HTTP REST requests and returns ResponseEntity
 *   - Service     : Contains business logic and manages the Model
 *   - DTO         : Data Transfer Object for incoming request data
 *   - Model       : Represents the AddressBook entity
 *
 * Author  : Kartikeya
 * Version : 1.0
 * Since   : 2026-03-22
 */

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AddressBookAppApplication {

    // Launches the embedded Tomcat server and starts the Spring application context
    public static void main(String[] args) {
        SpringApplication.run(AddressBookAppApplication.class, args);
    }
}
