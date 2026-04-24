# Hospital Management System - Technical Specification

## 1. Project Overview

**Project Name:** Hospital Management System
**Type:** REST API Backend
**Core Functionality:** A comprehensive hospital management system with full role-based access control, appointment scheduling, medical records, billing, and audit logging.
**Target Users:** Hospital staff (doctors, nurses, receptionists, pharmacists, lab technicians) and patients.

---

## 2. Technical Architecture

### 2.1 Technology Stack
- **Java 21** (LTS) with virtual threads (Project Loom)
- **Spring Boot 3.4.x**
- **PostgreSQL** (primary database)
- **Redis** (caching + session store)
- **Maven** (build tool)

### 2.2 Layered Architecture
- **Controller Layer** - REST endpoints, request/response handling
- **Service Layer** - Business logic, @Transactional
- **Repository Layer** - Data access, Spring Data JPA

### 2.3 API Design
- Versioned prefix: `/api/v1/...`
- RESTful conventions with correct HTTP verbs
- Standard response envelopes (success/error)
- Pagination on list endpoints
- Global exception handler

---

## 3. Domain Modules Specification

### 3.1 Authentication & Authorization
- JWT-based stateless authentication
- Roles: ADMIN, DOCTOR, NURSE, RECEPTIONIST, PATIENT, PHARMACIST, LAB_TECHNICIAN
- Password hashing with BCrypt
- Account lockout after 5 failed login attempts
- Refresh token rotation

### 3.2 User Management
- User entity with roles
- Profile management
- Enable/disable accounts
- Audit fields: createdAt, updatedAt, createdBy, updatedBy

### 3.3 Patient Management
- Patient entity with auto-generated MRN (Medical Record Number)
- Medical history, allergies, chronic conditions
- Emergency contact information
- Insurance details
- Soft delete support

### 3.4 Doctor Management
- Doctor profile with specializations
- Availability schedule and time slots
- Department assignment
- License/credential tracking

### 3.5 Appointment Management
- Appointment booking, rescheduling, cancellation
- Optimistic locking (@Version) for race condition prevention
- Idempotency key support
- Status: SCHEDULED, CONFIRMED, IN_PROGRESS, COMPLETED, CANCELLED, NO_SHOW
- Email reminders via Spring Mail

### 3.6 Medical Records (EMR)
- Diagnoses with ICD-10 codes
- Symptoms, visit notes
- Vital signs (BP, HR, temperature, weight, height)
- Access control by authorized roles

### 3.7 Prescription Management
- Medicine name, dosage, frequency, duration
- Linked to patient visit and doctor
- Prescription status tracking

### 3.8 Billing & Invoicing
- Auto-generated invoices per visit
- Line items: consultations, procedures, medications, lab tests
- Payment status: PENDING, PAID, PARTIAL, OVERDUE, CANCELLED, REFUNDED
- Revenue reports

### 3.9 Department Management
- Department CRUD
- Doctor-department assignment
- Head of department tracking

### 3.10 Lab Management
- Lab test orders and results
- Status: REQUESTED, IN_PROGRESS, COMPLETED, CANCELLED
- Access restricted to authorized roles

### 3.11 Pharmacy & Inventory
- Medication catalog
- Stock level tracking
- Low-stock alerts
- Expiry date tracking

### 3.12 Ward & Bed Management
- Ward and bed CRUD
- Bed status: AVAILABLE, OCCUPIED, MAINTENANCE
- Patient admission/discharge tracking

### 3.13 Notifications
- In-app notifications
- Email notifications
- Transactional outbox pattern

### 3.14 Audit Trail
- Immutable audit log table
- Tracks entity changes with actor and timestamp

---

## 4. API Response Formats

### 4.1 Success Response
```json
{
  "success": true,
  "message": "Operation successful",
  "data": { }
}
```

### 4.2 Paginated Response
```json
{
  "success": true,
  "message": "Operation successful",
  "data": [],
  "page": 0,
  "size": 20,
  "totalElements": 100,
  "totalPages": 5
}
```

### 4.3 Error Response
```json
{
  "success": false,
  "message": "Error message",
  "errors": ["error1", "error2"]
}
```

---

## 5. Database Schema

### 5.1 Core Entities
- users - User accounts with roles
- patients - Patient profiles with MRN
- doctors - Doctor profiles
- departments - Hospital departments
- appointments - Appointment scheduling
- medical_records - EMR data
- prescriptions - Prescriptions
- billing_invoices - Invoices and payments
- lab_orders - Lab test orders
- medications - Pharmacy inventory
- wards - Ward and bed management
- notifications - Notifications
- audit_logs - Audit trail

### 5.2 Common Fields (BaseEntity)
- id (UUID)
- createdAt, updatedAt
- createdBy, updatedBy
- deletedAt (for soft delete)

---

## 6. Security Configuration

### 6.1 JWT
- Access token: 15 minutes expiry
- Refresh token: 7 days expiry
- Token rotation on refresh

### 6.2 Rate Limiting
- Bucket4j on auth endpoints
- 10 requests per minute on login/register

### 6.3 CORS
- Configurable allowed origins
- Proper HTTP methods and headers

---

## 7. Caching Strategy

### 7.1 Redis Cache
- Doctor availability
- Medication catalog
- Department lists
- User sessions

### 7.2 Caffeine Cache
- Local short-lived caches
- Entity lookups

---

## 8. Logging

### 8.1 Structured Logging
- SLF4J + Logback
- MDC request tracing
- Log format: JSON with requestId, userId, role

### 8.2 Exclusion Rules
- No passwords in logs
- No tokens in logs
- No PII in logs

---

## 9. Testing Requirements

### 9.1 Unit Tests
- All service classes with Mockito
- MockMvc controller tests

### 9.2 Integration Tests
- Testcontainers with PostgreSQL
- Repository tests

### 9.3 Coverage Target
- Minimum 80% code coverage

---

## 10. Environment Configuration

### 10.1 Profiles
- dev - Development
- test - Testing
- prod - Production

### 10.2 Configuration
- application.yml per profile
- Environment variables for secrets
- No hardcoded credentials

---

## 11. Deliverables Checklist

- [ ] Maven pom.xml with dependencies
- [ ] Project structure
- [ ] Docker setup (Dockerfile, docker-compose.yml)
- [ ] Application configuration
- [ ] Flyway migrations
- [ ] Entity classes
- [ ] Repository interfaces
- [ ] Service classes
- [ ] REST controllers
- [ ] DTOs and MapStruct mappers
- [ ] Security configuration
- [ ] Exception handling
- [ ] Notification module
- [ ] Audit trail module
- [ ] Unit and integration tests
- [ ] README.md