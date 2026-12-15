# MediCare Hospital Management System — Full Project

Full project folders: backend + frontend + database script + Postman collection + documentation.

## Requirements
- JDK 21
- MySQL 8+
- Maven 3.9+ (or an IDE with Maven support)
- Modern browser

## 1. Create database
Open MySQL Workbench and run `database/create_database.sql`.

## 2. Configure backend
Open `medicare-hospital-backend/src/main/resources/application.properties` and set your MySQL username/password. Replace the JWT secret with a long random value of at least 32 bytes. Do not share or commit secrets.

## 3. Start backend
From the `medicare-hospital-backend` directory:

```bash
mvn clean spring-boot:run
```

Backend: `http://localhost:8080`

## 4. Start frontend
Open `frontend/index.html` with VS Code Live Server (recommended), usually `http://127.0.0.1:5500`. The frontend calls the backend API at `http://localhost:8080/api`.

## 5. Register / sign in
Use the frontend registration screen to create a PATIENT account, or use Postman:

`POST http://localhost:8080/api/auth/register`
```json
{"username":"patient1","email":"patient1@example.com","password":"Password123"}
```

Then sign in. The frontend stores the returned JWT in browser local storage and sends it as `Authorization: Bearer <token>`.

## API modules
`/api/patients`, `/api/doctors`, `/api/departments`, `/api/doctor-schedules`, `/api/appointments`, `/api/medical-records`, `/api/prescriptions`, `/api/prescription-items`, `/api/medicines`, `/api/lab-tests`, `/api/lab-orders`, `/api/lab-reports`, `/api/invoices`, `/api/invoice-items`, `/api/payments`, `/api/notifications`, `/api/audit-logs`.

Most module controllers support GET list, GET by ID, POST, PUT by ID and DELETE by ID. The allowed roles vary by module. Use the Postman collection in `postman/` to try the endpoints.

## Important
This is an educational starter, not a production-ready medical system. Generic CRUD is provided; advanced workflows such as patient/doctor record ownership, appointment conflict checks, clinical validation, invoice totals, payment reconciliation, and complete audit logging still require implementation and testing. Use synthetic patient data only. Maven was not available in the packaging environment, so build and verify locally with `mvn clean package` before relying on the project.
