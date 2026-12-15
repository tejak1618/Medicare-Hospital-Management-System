# Project structure

- `medicare-hospital-backend/` — Java 21, Spring Boot, Maven, Spring Data JPA, Spring Security, JWT.
- `frontend/` — responsive HTML, CSS and vanilla JavaScript dashboard; calls the backend at `http://localhost:8080/api`.
- `database/` — database creation script. Hibernate creates entity tables during development.
- `postman/` — Postman collection for authentication and sample module requests.

## Roles
ADMIN, DOCTOR, RECEPTIONIST, PATIENT, ACCOUNTANT. The backend seeds role names and restricts module endpoints by role. Public registration creates PATIENT accounts only.

## Important scope note
This is a runnable educational full-stack starter. The generic CRUD controllers expose basic operations and role allow-lists, but they do not yet implement all real-world hospital rules: patient/doctor row ownership, appointment overlap validation, complete invoice calculations, payment reconciliation/refunds, full audit trails, and hardened production privacy controls. Use synthetic data only. Do not deploy with real patient records without a security and clinical workflow review.
