# 🏢 Company–Employee Management API

A modular RESTful API built with **Scala + Spring Boot**, designed to manage companies and their employees. This project demonstrates a classic one-to-many relationship, DTO validation, global exception handling, and PostgreSQL integration — ideal for mentoring, recording, or educational reuse.

---

## 📦 Technologies Used

- **Language**: Scala
- **Framework**: Spring Boot
- **Database**: PostgreSQL
- **ORM**: JPA (Hibernate)
- **Validation**: Jakarta Bean Validation (JSR-380)
- **Mapping**: ModelMapper
- **Build Tool**: sbt or Maven
- **Error Handling**: Custom exceptions with global handler

---

## 🧱 Entity Overview

### `CompanyEntity`
- `id: Long` – auto-generated
- `name: String` – required, unique, 3–75 characters
- `industry: String` – required, 3–75 characters
- `employees: List[EmployeeEntity]` – one-to-many relationship

### `EmployeeEntity`
- `id: Long` – auto-generated
- `name: String` – required, 5–75 characters
- `position: String` – required, 3–75 characters
- `salary: Double` – must be between 1000.00 and 15000.00
- `company: CompanyEntity` – many-to-one relationship

---

## ✅ DTO Validation

### `CompanyDto`
- Validates `name` and `industry` fields
- Includes `employeesIds` array for linking

### `EmployeeDto`
- Validates `name`, `position`, `salary`, and `companyId`
- Ensures salary range and positive company reference

---

## 🔁 Conversion Layer

- `TempConverter` handles bidirectional mapping between DTOs and entities
- Uses ModelMapper and repository lookups to resolve relationships
- Ensures clean separation of concerns between API and persistence layers

---

## 🗂️ Repository Layer

- `CompanyRepository`: extends `JpaRepository`, includes `findByName`
- `EmployeeRepository`: includes native query `findAllByCompany(companyId)`

---

## ⚙️ Service Layer

### `CompanyServiceImpl`
- Adds, updates, deletes, and retrieves companies
- Prevents duplicate entries via `ExistingInstanceException`
- Converts between DTO and entity using `TempConverter`

### `EmployeeServiceImpl`
- Adds, updates, deletes, and retrieves employees
- Ensures valid company reference before storing
- Supports filtering by company ID

---

## 🌐 REST Endpoints

### `/api/companies`
- `GET /` → List all companies
- `GET /{id}` → Get company details
- `POST /` → Create a new company
- `PUT /{id}` → Update existing company
- `DELETE /{id}` → Delete company and its employees

### `/api/employees`
- `GET /` → List all employees
- `GET /{id}` → Get employee details
- `GET /byCompany/{companyId}` → List employees by company
- `POST /` → Create a new employee
- `PUT /{id}` → Update existing employee
- `DELETE /{id}` → Delete employee

---

## ⚠️ Exception Handling

Custom exceptions are used to handle validation and business logic errors:
- `DataNotValidatedException` → HTTP 400
- `ExistingInstanceException` → HTTP 409
- `InstanceUndefinedException` → HTTP 422

All exceptions are globally handled via `ErrorsController` using `@RestControllerAdvice`.

---

## 🛠️ Configuration

PostgreSQL connection is configured in `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/company-db
spring.datasource.username=postgres
spring.datasource.password=1111
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.show-sql=false


🚀 How to Run
Clone the repository git clone https://github.com/radovan85/company-managment-api.git

Configure PostgreSQL credentials in application.properties

Build and run the project sbt run or mvn spring-boot:run

📄 License & Credits
This project was developed by Milan Radovanović for educational and mentoring purposes. You are free to reuse, adapt, or extend the code with proper attribution.

🎓 Showcase Goals
Demonstrate one-to-many relationships using JPA

Apply DTO mapping and validation

Implement global exception handling

Provide a clean, educational structure suitable for mentoring, recording, or reuse

📢 Legal Notice
This project was recorded as part of a livecoding session for Postwork AI. Postwork AI reserves all rights to the recorded material and its usage. The code and video content may be used by Postwork AI for educational, commercial, or training purposes.