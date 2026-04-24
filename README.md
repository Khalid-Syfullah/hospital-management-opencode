# Hospital Management System

A production-grade Hospital Management System backend built with Java 21, Spring Boot 3.x, and PostgreSQL.

## Technology Stack

- **Java 21** with virtual threads (Project Loom)
- **Spring Boot 3.4.x**
- **PostgreSQL** (primary database)
- **Redis** (caching + session store)
- **Flyway** (database migrations)
- **MapStruct** (DTO mapping)
- **JWT** (authentication)
- **OpenAPI 3** (Swagger documentation)

## Features

- Role-based access control (ADMIN, DOCTOR, NURSE, RECEPTIONIST, PATIENT, PHARMACIST, LAB_TECHNICIAN)
- JWT authentication with refresh token rotation
- Patient management with MRN generation
- Doctor profile management
- Appointment scheduling with conflict detection
- Medical records (EMR)
- Prescription management
- Lab order tracking
- Billing & invoicing
- Pharmacy inventory
- Ward & bed management
- Notifications with transactional outbox
- Full audit trail

## Architecture

- **Layered Architecture**: Controller → Service → Repository
- **DTO Pattern**: Separate Request/Response DTOs
- **API Design**: RESTful conventions with versioned endpoints

## Getting Started

### Prerequisites

- Java 21
- Maven 3.8+
- PostgreSQL 14+
- Redis 7+

### Setup

1. Clone the repository
2. Run the SQL migrations:
   ```bash
   mvn flyway:migrate
   ```

3. Configure environment variables:
   ```bash
   export DB_URL=jdbc:postgresql://localhost:5432/hospital_db
   export DB_USERNAME=postgres
   export DB_PASSWORD=postgres
   export REDIS_HOST=localhost
   export JWT_SECRET=your-secret-key
   ```

4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

### Docker Setup

```bash
docker-compose up -d
```

The application will be available at http://localhost:8080

### Swagger Documentation

In development mode, access Swagger UI at: http://localhost:8080/swagger-ui.html

## API Endpoints

### Authentication
- `POST /api/v1/auth/register` - Register new user
- `POST /api/v1/auth/login` - Login
- `POST /api/v1/auth/refresh` - Refresh token
- `POST /api/v1/auth/logout` - Logout

### Users
- `POST /api/v1/users` - Create user
- `GET /api/v1/users` - List all users
- `GET /api/v1/users/{id}` - Get user by ID
- `PUT /api/v1/users/{id}` - Update user
- `POST /api/v1/users/{id}/enable` - Enable user
- `POST /api/v1/users/{id}/disable` - Disable user

### Patients
- `POST /api/v1/patients` - Create patient
- `GET /api/v1/patients` - List patients (paginated)
- `GET /api/v1/patients/{id}` - Get patient
- `GET /api/v1/patients/mrn/{mrn}` - Get by MRN
- `PUT /api/v1/patients/{id}` - Update patient
- `DELETE /api/v1/patients/{id}` - Delete patient

### Doctors
- `POST /api/v1/doctors` - Create doctor
- `GET /api/v1/doctors` - List doctors
- `GET /api/v1/doctors/{id}` - Get doctor
- `PUT /api/v1/doctors/{id}` - Update doctor
- `DELETE /api/v1/doctors/{id}` - Delete doctor

### Departments
- `POST /api/v1/departments` - Create department
- `GET /api/v1/departments` - List departments
- `GET /api/v1/departments/{id}` - Get department
- `PUT /api/v1/departments/{id}` - Update department
- `DELETE /api/v1/departments/{id}` - Delete department

### Appointments
- `POST /api/v1/appointments` - Create appointment
- `GET /api/v1/appointments/{id}` - Get appointment
- `GET /api/v1/appointments/patient/{patientId}` - Get by patient
- `GET /api/v1/appointments/doctor/{doctorId}` - Get by doctor
- `POST /api/v1/appointments/{id}/confirm` - Confirm
- `POST /api/v1/appointments/{id}/reschedule` - Reschedule
- `POST /api/v1/appointments/{id}/cancel` - Cancel

### Medical Records
- `POST /api/v1/medical-records` - Create record
- `GET /api/v1/medical-records/{id}` - Get record
- `GET /api/v1/medical-records/patient/{patientId}` - Get by patient

### Prescriptions
- `POST /api/v1/prescriptions` - Create prescription
- `GET /api/v1/prescriptions/patient/{patientId}` - Get by patient
- `PUT /api/v1/prescriptions/{id}/status` - Update status

### Lab Orders
- `POST /api/v1/lab-orders` - Create lab order
- `GET /api/v1/lab-orders/patient/{patientId}` - Get by patient
- `PUT /api/v1/lab-orders/{id}/status` - Update status/result

### Billing
- `POST /api/v1/billing/invoices` - Create invoice
- `GET /api/v1/billing/invoices/{id}` - Get invoice
- `GET /api/v1/billing/invoices/patient/{patientId}` - Get by patient
- `PUT /api/v1/billing/invoices/{id}/pay` - Record payment

### Pharmacy
- `POST /api/v1/pharmacy/medications` - Add medication
- `GET /api/v1/pharmacy/medications` - List medications
- `PUT /api/v1/pharmacy/medications/{id}/stock` - Update stock
- `GET /api/v1/pharmacy/medications/low-stock` - Low stock items

### Wards
- `POST /api/v1/wards` - Create ward
- `GET /api/v1/wards` - List wards
- `POST /api/v1/wards/{id}/beds` - Add bed
- `PUT /api/v1/beds/{id}/status` - Update bed status

### Notifications
- `POST /api/v1/notifications` - Create notification
- `GET /api/v1/notifications/user/{userId}` - Get user notifications
- `PUT /api/v1/notifications/{id}/read` - Mark as read

### Audit
- `GET /api/v1/audit-logs/entity/{entityType}/{entityId}` - Get entity audit logs
- `GET /api/v1/audit-logs/actor/{actor}` - Get actor audit logs
- `GET /api/v1/audit-logs` - Get all audit logs

## Testing

```bash
mvn test
```

## Environment Variables

| Variable | Description | Default |
|----------|-------------|---------|
| DB_URL | PostgreSQL connection URL | jdbc:postgresql://localhost:5432/hospital_db |
| DB_USERNAME | Database username | postgres |
| DB_PASSWORD | Database password | postgres |
| REDIS_HOST | Redis host | localhost |
| REDIS_PORT | Redis port | 6379 |
| JWT_SECRET | JWT signing key | (required) |
| SWAGGER_ENABLED | Enable Swagger UI | true |

## License

Proprietary - All Rights Reserved

## Contact

For support, contact: admin@hospital.com