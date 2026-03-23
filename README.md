# Address Book App - BridgeLabz Spring Boot Assignment

A Spring Boot REST API for the Address Book Application.

## Author
Kartikeya

## Section 1: Address Book App Setup
| Branch | Description |
|--------|-------------|
| UC1-addressbook-setup | Spring Boot project setup with all dependencies and base REST controller |
| UC2-rest-controller | REST Controller with GET, GET by ID, POST, PUT, DELETE and MySQL properties |

## Section 2: DTO, Model and Service Layer
| Branch | Description |
|--------|-------------|
| UC1-dto-and-model | Introduce AddressBookDTO and AddressBook Model |
| UC2-service-layer | Introduce Service Layer with @Autowired Dependency Injection |
| UC3-service-store-data | Service Layer stores AddressBook data in-memory as a List |

## Dependencies
- Spring Web
- Spring Boot DevTools
- Spring Data JPA
- MySQL Driver
- Validation

## Run
mvn spring-boot:run

## CURL Commands
curl localhost:8080/addressbookservice/ -w "\n"
curl localhost:8080/addressbookservice/get/1 -w "\n"
curl -X POST -H "Content-Type: application/json" -d "{\"name\":\"John\",\"phoneNumber\":\"9876543210\",\"address\":\"Bangalore\"}" "http://localhost:8080/addressbookservice/create" -w "\n"
curl -X PUT -H "Content-Type: application/json" -d "{\"name\":\"John\",\"phoneNumber\":\"9876543210\",\"address\":\"Mumbai\"}" "http://localhost:8080/addressbookservice/update/1" -w "\n"
curl -X DELETE localhost:8080/addressbookservice/delete/1 -w "\n"
