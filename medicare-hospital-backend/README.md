# MediCare – Hospital Management System

A full-stack Hospital Management System developed using **Java, Spring Boot, Spring Security, MySQL, HTML, CSS, and JavaScript**.

MediCare is designed to simplify hospital operations by managing patients, doctors, appointments, medical records, prescriptions, laboratory services, billing, medicines, and notifications through a centralized application.

## 1. Project Overview

The MediCare Hospital Management System provides role-based access for five types of users:

- **Administrator** – Manages hospital operations and system users.
- **Doctor** – Manages appointments, medical records, and prescriptions.
- **Receptionist** – Handles patient registration and appointment management.
- **Patient** – Accesses personal hospital-related information.
- **Accountant** – Manages invoices, payments, and billing records.

## 2. Technologies Used

### Backend
- Java
- Spring Boot 3.4.5
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- JWT Authentication
- Maven

### Frontend
- HTML5
- CSS3
- JavaScript

### Development Tools
- Visual Studio Code
- MySQL
- Postman
- Git and GitHub

## 3. Project Structure

```text
medicare-hospital-project/
│
├── frontend/
│   ├── index.html
│   ├── css/
│   │   └── styles.css
│   └── js/
│       └── app.js
│
├── medicare-hospital-backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/medicare/hospital/
│   │   │   │       ├── config/
│   │   │   │       ├── controller/
│   │   │   │       ├── dto/
│   │   │   │       ├── entity/
│   │   │   │       ├── repository/
│   │   │   │       ├── security/
│   │   │   │       └── service/
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
│
└── README.md
```

## 4. Main Modules

| Module | Description |
|---|---|
| Authentication | User registration and login |
| User Management | Role-based user access |
| Patient Management | Patient information management |
| Doctor Management | Doctor profiles and details |
| Department Management | Hospital department management |
| Appointment Management | Appointment scheduling |
| Medical Records | Patient medical history |
| Prescription Management | Doctor prescriptions |
| Laboratory | Lab tests and reports |
| Billing | Invoices and payments |
| Medicine Management | Medicine information |
| Notifications | Hospital notifications |

## 5. User Roles and Access

The application supports five roles:

- `ADMIN`
- `DOCTOR`
- `RECEPTIONIST`
- `PATIENT`
- `ACCOUNTANT`

Spring Security and JWT are used to protect authenticated endpoints. Access to individual operations is controlled through role-based authorization.

New users registering through the public registration endpoint are assigned the `PATIENT` role by default.

## 6. Database Configuration

The backend uses MySQL.

Create the database:

```sql
CREATE DATABASE medicare_db;
```

Configure your database credentials in:

`medicare-hospital-backend/src/main/resources/application.properties`

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/medicare_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_PASSWORD` with your local MySQL password.

**Security note:** Do not commit real database passwords or JWT secrets to GitHub. Use environment variables or local configuration for sensitive values.

## 7. How to Run the Backend

### Prerequisites
- JDK 21 or compatible Java installation
- Maven
- MySQL Server

### Steps

1. Open the `medicare-hospital-backend` folder in the terminal.
2. Make sure MySQL is running.
3. Verify the database configuration.
4. Run:

```bash
mvn clean install
```

5. Start the Spring Boot application:

```bash
mvn spring-boot:run
```

Backend base URL:

```text
http://localhost:8080
```

## 8. How to Run the Frontend

1. Open the `frontend` folder.
2. Open `index.html` in your browser, preferably using the VS Code Live Server extension.
3. Make sure the backend is running on port `8080`.
4. Register or log in to access the application.

The frontend communicates with the backend through REST APIs.

## 9. Authentication APIs

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Authenticate a user |

After successful login, the backend returns a JWT token. The frontend stores the token in the browser session and uses it when making authenticated API requests.

## 10. Key Features

- JWT-based authentication.
- Role-based authorization.
- Secure password storage using BCrypt.
- RESTful backend architecture.
- Database integration using Spring Data JPA.
- Centralized API communication.
- Hospital management modules.
- Responsive frontend interface.

## 11. Future Enhancements

- Dashboard analytics and reports.
- Email and SMS notifications.
- Online appointment booking.
- Patient self-service portal.
- Advanced search and filtering.
- Automated testing and deployment.
- Cloud deployment.

## 12. Author

**Teja Swaroop Korrapati**

Computer Science and Engineering – Cyber Security

Project: MediCare Hospital Management System

---

**Note:** This project is developed for educational and portfolio purposes. Some modules and integrations may require further implementation and testing before production deployment.