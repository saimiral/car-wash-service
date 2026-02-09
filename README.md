# Car Wash Service API

RESTful web εφαρμογή διαχείρισης ραντεβού πλυντηρίου αυτοκινήτων, υλοποιημένη με Spring Boot.

---

## Stack

- Java / Spring Boot
- Spring Security (Basic Authentication & RBAC)
- Hibernate / JPA (ORM)
- H2 Database
- Maven

---

##  Αρχιτεκτονική

- Controller Layer (REST endpoints)
- Service Layer (Business Logic)
- Repository Layer (Data Access μέσω ORM)

Το frontend θα υλοποιηθεί ως SPA και θα επικοινωνεί με το backend μέσω REST.

---

## Authentication / Authorization

Basic Authentication με RBAC:

- ADMIN
  - Διαχείριση υπηρεσιών
  - Προβολή όλων των ραντεβού

- USER
  - Δημιουργία ραντεβού
  - Προβολή προσωπικών ραντεβού
  - Ακύρωση ραντεβού

---

## User Stories

- Εγγραφή και σύνδεση χρηστών  
- Διαχείριση υπηρεσιών πλυσίματος  
- Κράτηση ραντεβού  
- Ακύρωση ραντεβού  
- Προβολή ραντεβού χρήστη  
- Προβολή όλων των ραντεβού από admin  
