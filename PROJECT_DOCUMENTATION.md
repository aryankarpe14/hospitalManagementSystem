# HealthTrack Hospital Management System - Project Documentation

**Generated:** 2026-12-27  
**Project Type:** Full-stack Java Spring Boot + React hospital management system  
**Status:** Verified — all critical and most non-critical items pass

---

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Backend Architecture](#2-backend-architecture)
3. [Frontend Architecture](#3-frontend-architecture)
4. [Domain Model](#4-domain-model-entities)
5. [API Documentation](#5-api-documentation)
6. [Database & Migrations](#6-database--migrations)
7. [Configuration](#7-configuration)
8. [Testing Strategy](#8-testing-strategy)
9. [Security](#9-security)
10. [Known Issues & Workarounds](#10-known-issues--workarounds)
11. [Build & Deployment](#11-build--deployment)
12. [Development Commands](#12-development-commands)

---

## 1. Project Overview

**HealthTrack** (formerly MediCore) is a full-stack hospital management system that modernizes an existing Java hospital management project into a responsive web application. The system provides complete CRUD workflows for hospital operations including patients, doctors, staff, facilities, laboratory facilities, and medicines.

**Key Achievements:**
- ✅ Backend: `mvn clean package` → BUILD SUCCESS, 53/53 tests passing
- ✅ Frontend: `npm run build` → production build successful, 0 TypeScript errors
- ✅ All 6 module CRUD operations verified against running server
- ✅ CORS configuration fixed and verified
- ✅ Flyway migrations enabled and applied
- ✅ 4 ESLint unused-import errors resolved

**Critical Constraint:** Do not expose real patient data in demo data, logs, screenshots, or seed files.

---

## 2. Backend Architecture

### Technology Stack

| Layer | Technology | Details |
|-------|-----------|---------|
| Framework | Spring Boot 3.2.5 | With auto-configuration |
| Language | Java 21 | OpenJDK 21 |
| Persistence | Spring Data JPA + Hibernate | Database abstraction |
| Database | H2 in-memory (dev), MySQL/PostgreSQL (prod) | Configurable via `application.yml` |
| Migrations | Flyway | Enabled via `spring.flyway.enabled: true` |
| Web | Spring MVC | RESTful API endpoints |
| Testing | JUnit 5, MockMvc, Mockito BDDMockito | 53 tests across 6 modules |
| Build | Maven | `pom.xml` at root |

### Project Structure (Backend)

```
backend/
├── src/main/java/com/medicore/
│   ├── HospitalManagementApplication.java  # Main Spring Boot app
│   ├── config/                 # CORS, OpenAPI config
│   ├── controller/             # REST controllers (6 modules)
│   ├── service/                # Business logic layer
│   ├── repository/             # Spring Data JPA repos
│   ├── entity/                 # JPA entities (6 tables)
│   ├── dto/                    # Request/response DTOs
│   │   ├── request/            # Input DTOs
│   │   └── response/           # Output DTOs
│   ├── exception/              # Custom exceptions + GlobalExceptionHandler
│   └── mapper/                 # MapStruct-like mapping (manual)
│
├── src/main/resources/
│   ├── application.yml         # Main configuration
│   └── db/migration/           # Flyway SQL migrations
│
└── pom.xml                     # Maven dependencies
```

### Key Configuration (`application.yml`)

```yaml
spring:
  application:
    name: medicore-hospital-management
  datasource:
    url: jdbc:h2:mem:medicoredb;DB_CLOSE_DELAY=-1
    username: sa
    password:  # empty
    driver-class-name: org.h2.Driver
  jpa:
    hibernate:
      ddl-auto: validate  # validate only, no auto-create
    show-sql: false
    properties:
      hibernate:
        format_sql: true
        dialect: org.hibernate.dialect.H2Dialect
  flyway:
    enabled: true  # CRITICAL: was false, caused cold-start failure

server:
  port: ${PORT:8081}  # configurable environment variable

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: always

logging:
  level:
    com.medicore: INFO
    org.springframework.web: DEBUG
    org.hibernate.SQL: DEBUG

springdoc:
  api-docs:
    path: /api-docs
  swagger-ui:
    path: /swagger-ui.html
    operations-sorter: method
    tags-sorter: case-insensitive
```

### Critical Fixes Applied

1. **Flyway enabled** (`flyway.enabled: false` → `true`): Fixed cold-start `Schema-validation: missing table [doctors]` failure
2. **CORS configuration**: Implemented `WebMvcConfigurer.addCorsMappings()` instead of relying on `CorsConfigurationSource` bean alone; removed `@EnableWebMvc` that was disabling Spring Boot auto-configuration; changed `allowedMethods(List)` to varargs; narrowed mapping from `/**` to `/api/**`
3. **Mockito `InvalidUseOfMatchersException`**: Wrapped raw strings in `eq()` in all `given()` calls across 6 controller test files
4. **StaffController path mismatch**: Updated tests from `/filter/designation` → `/designation` and `/filter/department` → `/department`

### Entity Model

| Entity | Table | Key Fields |
|--------|-------|-----------|
| `Patient` | `patients` | id, patientId, name, disease, sex, age, admissionStatus, createdAt, updatedAt |
| `Doctor` | `doctors` | id, doctorId, name, specialization, sex, qualification, createdAt, updatedAt |
| `Staff` | `staff` | id, staffId, name, designation, department, salary, createdAt, updatedAt |
| `Facility` | `facilities` | id, facilityCode, name, location, capacity, availableBeds, createdAt, updatedAt |
| `LabFacility` | `lab_facilities` | id, facilityCode, name, location, capacity, availableBeds, createdAt, updatedAt |
| `Medicine` | `medicines` | id, medicineName, category, price, expiryDate, lowStockThreshold, totalInventoryQuantity, lowStockCount, createdAt, updatedAt |

### DTOs (Key Examples)

**PatientRequest:**
- patientId: String
- name: String
- disease: String
- sex: String (MALE/FEMALE)
- admissionStatus: String (REGISTERED/ADMITTED/DISCHARGED)
- age: Integer

**DoctorResponse:**
- doctorId: String
- name: String
- specialization: String
- qualification: String
- sex: String

**PageResponse<T>:**
- content: List<T>
- totalElements: long
- totalPages: int
- number: int
- size: int
- last: boolean
- first: boolean

---

## 3. Frontend Architecture

### Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| React | 18 | UI library |
| TypeScript | latest | Type safety |
| Vite | 5.4.21 | Dev server + build tool |
| Tailwind CSS | latest | Styling |
| React Hook Form | latest | Form handling |
| Zod | latest | Schema validation |
| TanStack Table | latest | Data tables |
| Recharts | latest | Data visualization |
| Framer Motion | latest | Animations |
| Lucide React | latest | Icons |

### Project Structure (Frontend)

```
frontend/
├── src/
│   ├── components/          # Reusable UI components
│   │   ├── Button.tsx       # Generic button with variants
│   │   ├── Input.tsx        # Form input with label
│   │   ├── Select.tsx       # Dropdown select component
│   │   ├── Table.tsx        # TanStack Table wrapper
│   │   ├── Card.tsx         # Card component with KPI style
│   │   ├── KPICard.tsx      # KPI statistic card
│   │   └── Modal.tsx        # Reusable modal dialog
│   ├── hooks/
│   │   └── useApi.ts        # Custom API hooks (fetch wrapper)
│   ├── layouts/
│   │   └── MainLayout.tsx   # Sidebar + top bar layout
│   ├── pages/               # Page components (one per module)
│   │   ├── DashboardPage.tsx   # KPI cards + stats
│   │   ├── PatientsPage.tsx    # Patient CRUD table
│   │   ├── DoctorsPage.tsx     # Doctor management
│   │   ├── StaffPage.tsx       # Staff management
│   │   ├── MedicinesPage.tsx   # Medicine inventory
│   │   ├── FacilitiesPage.tsx  # Hospital facilities
│   │   └── LabFacilitiesPage.tsx  # Lab facilities
│   ├── services/
│   │   └── api.ts           # API client with fetch wrapper
│   ├── types/
│   │   └── index.ts         # TypeScript type definitions
│   └── styles/
│       └── index.css        # Tailwind imports
├── package.json
└── vite.config.ts
```

### Key Files

**`useApi.ts`** - Custom API hooks:
```typescript
// API service with base URL configuration
// Exports: getPatients(), getDoctors(), getStaff(), getMedicines(),
//          getFacilities(), getLabFacilities(), createPatient(), etc.

// Removed unused imports: Staff, PageResponse (4 errors fixed)
// Original had 4 unused-import ESLint errors, all resolved
```

**`api.ts`** - API client:
- Base URL from `VITE_API_URL` env variable or `/api/v1` default
- Fetch wrapper with JSON content-type handling
- Error response parsing
- Supports credentials for CORS

**`vite.config.ts`** - Vite configuration:
- Dev server on port 5173
- Proxy: `/api` → `http://localhost:8081`
- React plugin enabled
- CSS processing with Tailwind

**`types/index.ts`** - TypeScript interfaces:
- `PageResponse<T>` generic pagination interface
- Patient/Doc tor/Staff/Medicine/ Facility response types
- Error response types

### Available Scripts

```bash
npm run dev           # Start development server (port 5173)
npm run build         # Production build → dist/ folder
npm run lint          # ESLint check
npx tsc --noEmit      # TypeScript type check (0 errors)
```

### Frontend-Backend API Alignment

All frontend API calls match backend controllers. Verified against `API_INTEGRATION_REPORT.md`:

| Frontend Call | Backend Endpoint | Status |
|--------------|------------------|--------|
| `getPatients()` → `GET /api/v1/patients` | `PatientController` | ✓ |
| `getDoctors()` → `GET /api/v1/doctors` | `DoctorController` | ✓ |
| `getStaff()` → `GET /api/v1/staff` | `StaffController` | ✓ |
| `getMedicines()` → `GET /api/v1/medicines` | `MedicineController` | ✓ |
| `getFacilities()` → `GET /api/v1/facilities` | `FacilityController` | ✓ |
| `getLabFacilities()` → `GET /api/v1/lab-facilities` | `LabFacilityController` | ✓ |

Search/filter endpoints also verified:
- `/search`, `/specialization`, `/by-category`, `/by-location`
- Distinct endpoints: `/specializations`, `/distinct-designations`, `/distinct-departments`, `/distinct-locations`

### Known Type Mismatches (Low Impact)

| Field | Backend Type | Frontend Type | Impact |
|-------|-------------|---------------|--------|
| `Doctor.sex` | `String` (enum `@Enumerated(EnumType.STRING)`) | `'MALE' \| 'FEMALE' \| 'OTHER'` | Minor - frontend receives strings |
| `Medicine.expiryDate` | `String` (no format) | `string` | Low - ensure ISO 8601 format |
| `MedicineResponse.price` | `BigDecimal` | `number` | Low - JSON may serialize as string |
| `StaffResponse.salary` | `BigDecimal` | `number` | Low - same as above |
| `DoctorResponse.salary` | `BigDecimal` | `number` | Low - same as above |

---

## 4. Domain Model Entities

### Patient (`com.medicore.entity.Patient`)

```java
@Entity
@Table(name = "patients")
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String patientCode;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(length = 200)
    private String disease;
    
    @Column(nullable = false, length = 20)
    private String sex;  // "MALE", "FEMALE"
    
    @Column(nullable = false)
    private Integer age;
    
    @Column(nullable = false)
    private String admissionStatus;  // "REGISTERED", "ADMITTED", "DISCHARGED"
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructors, getters, setters
}
```

### Doctor (`com.medicore.entity.Doctor`)

```java
@Entity
@Table(name = "doctors")
public class Doctor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String doctorCode;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(length = 100)
    private String specialization;  // Cardiology, Neurology, etc.
    
    @Column(length = 50)
    private String qualification;
    
    @Column(nullable = false, length = 20)
    private String sex;  // "MALE", "FEMALE"
    
    private Double salary;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructors, getters, setters
}
```

### Staff (`com.medicore.entity.Staff`)

```java
@Entity
@Table(name = "staff")
public class Staff {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String staffCode;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(length = 50)
    private String designation;  // Doctor, Nurse, Admin, etc.
    
    @Column(length = 50)
    private String department;  // Cardiology, Administration, etc.
    
    private Double salary;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructors, getters, setters
}
```

### Facility (`com.medicore.entity.Facility`)

```java
@Entity
@Table(name = "facilities")
public class Facility {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String facilityCode;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(length = 200)
    private String location;
    
    private Integer capacity;
    
    private Integer availableBeds;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructors, getters, setters
}
```

### LabFacility (`com.medicore.entity.LabFacility`)

```java
@Entity
@Table(name = "lab_facilities")
public class LabFacility {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 50)
    private String facilityCode;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(length = 200)
    private String location;
    
    private Integer capacity;
    
    private Integer availableBeds;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructors, getters, setters
}
```

### Medicine (`com.medicore.entity.Medicine`)

```java
@Entity
@Table(name = "medicines")
public class Medicine {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 100)
    private String medicineName;
    
    @Column(length = 50)
    private String category;  // Tablet, Syrup, Injection, etc.
    
    private BigDecimal price;
    
    @Column(length = 50)
    private String expiryDate;  // String, no format enforced (YYYY-MM-DD recommended)
    
    private Integer totalInventoryQuantity;
    
    private Integer lowStockThreshold;
    
    private Integer lowStockCount;
    
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Constructors, getters, setters
}
```

---

## 5. API Documentation

### Base URL

```
http://localhost:8081/api/v1
```

### Endpoint Reference

| Module | Endpoint | Methods | Description |
|--------|----------|---------|-------------|
| **Patients** | `/api/v1/patients` | GET, POST, GET/{id}, PUT/{id}, DELETE/{id} | Full CRUD for patient records |
| | `/api/v1/patients/search` | GET | Search patients by name |
| | `/api/v1/patients/specialization` | GET | Filter by specialization (Doctors) |
| **Doctors** | `/api/v1/doctors` | GET, POST, GET/{id}, PUT/{id}, DELETE/{id} | Full CRUD for doctor records |
| | `/api/v1/doctors/search` | GET | Search doctors by name |
| | `/api/v1/doctors/specialization` | GET | Filter doctors by specialization |
| | `/api/v1/doctors/specializations` | GET | List distinct specializations |
| **Staff** | `/api/v1/staff` | GET, POST, PUT/{id}, DELETE/{id} | Full CRUD for staff records |
| | `/api/v1/staff/designation` | GET | List distinct designations |
| | `/api/v1/staff/department` | GET | List distinct departments |
| | `/api/v1/staff/search` | GET | Search staff by name |
| **Medicines** | `/api/v1/medicines` | GET, POST, GET/{id}, PUT/{id}, DELETE/{id} | Full CRUD for medicine records |
| | `/api/v1/medicines/search` | GET | Search medicines by name |
| | `/api/v1/medicines/by-category` | GET | Filter medicines by category |
| | `/api/v1/medicines/low-stock` | GET | Low stock medicines |
| | `/api/v1/medicines/expiring-soon` | GET | Expiring soon medicines |
| **Facilities** | `/api/v1/facilities` | GET, POST, GET/{id}, PUT/{id}, DELETE/{id} | Full CRUD for facility records |
| | `/api/v1/facilities/search` | GET | Search facilities |
| | `/api/v1/facilities/by-location` | GET | Filter facilities by location |
| **Lab Facilities** | `/api/v1/lab-facilities` | GET, POST, GET/{id}, DELETE/{id} | CRUD for lab facilities |
| | `/api/v1/lab-facilities/search` | GET | Search lab facilities |
| **Dashboard** | `/api/v1/dashboard/summary` | GET | Summary statistics KPIs |

### Request/Response Formats

**GET `/api/v1/patients?page=0&size=5`**

Response (`PageResponse<PatientResponse>`):
```json
{
  "content": [...],
  "totalElements": 150,
  "totalPages": 30,
  "number": 0,
  "size": 5,
  "last": false,
  "first": true
}
```

**POST `/api/v1/patients`**

Request Body:
```json
{
  "patientCode": "PAT-TEST-001",
  "name": "John Doe",
  "disease": "Hypertension",
  "sex": "MALE",
  "admissionStatus": "REGISTERED",
  "age": 30
}
```

Response (201 Created): `PatientResponse` object

**GET `/api/v1/doctors/search?name=Cardiology`**

Response: List of doctors matching the search

**PATCH `/api/v1/medicines/{id}/inventory?quantity=10`**

Request Body:
```json
{
  "quantity": 10
}
```
Updates inventory quantity for a medicine.

### CORS Configuration

All API endpoints support CORS with these headers:

```
Access-Control-Allow-Origin: http://localhost:5173 (dev), http://localhost:3000, http://localhost:8080
Access-Control-Allow-Methods: GET, POST, PUT, DELETE, PATCH, OPTIONS
Access-Control-Allow-Headers: *
Access-Control-Allow-Credentials: true
Access-Control-Max-Age: 3600
```

Preflight (OPTIONS) requests return 200 OK with full CORS headers.

### Error Response Format

```json
{
  "timestamp": "2026-12-16T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Patient not found with id: 999",
  "path": "/api/v1/patients/999"
}
```

Handled by `GlobalExceptionHandler` across all controllers.

---

## 6. Database & Migrations

### Flyway Migrations

Migrations are located at `backend/src/main/resources/db/migration/`:

| Version | Filename | Description |
|---------|----------|-------------|
| V1 | `V1__create_tables.sql` | Creates all 6 tables + seed data |
| V2 | `V2__seed_data.sql` | Inserts synthetic demo data |

### V1__create_tables.sql (Key Contents)

Creates tables with all entities:
- `patients` table with columns: id, patient_code, name, disease, sex, age, admission_status, created_at, updated_at
- `doctors` table with columns: id, doctor_code, name, specialization, sex, qualification, salary, created_at, updated_at
- `staff` table with columns: id, staff_code, name, designation, department, salary, created_at, updated_at
- `facilities` table with columns: id, facility_code, name, location, capacity, available_beds, created_at, updated_at
- `lab_facilities` table with columns: id, facility_code, name, location, capacity, available_beds, created_at, updated_at
- `medicines` table with columns: id, medicine_name, category, price, expiry_date, total_inventory_quantity, low_stock_threshold, low_stock_count, created_at, updated_at
- Primary keys, unique constraints, indexes

### V2__seed_data.sql (Key Contents)

Inserts synthetic demo data only — no real patient data:

```sql
-- Patients: PAT001 through PAT006 (generic records)
-- Doctors: DOC001 through DOC006 (generic records)  
-- Staff: STAFF001 through STAFF006 (generic records)
-- Facilities: FAC001 through FAC003
-- Lab Facilities: LAB001 through LAB003
-- Medicines: MED001 through MED010
-- All data is synthetic and non-identifying
```

### H2 Database Configuration

- **JDBC URL**: `jdbc:h2:mem:medicoredb;DB_CLOSE_DELAY=-1`
- **Username**: sa
- **Password**: (empty)
- **DDL-auto**: validate (does not create schema; Flyway handles migration)
- **Console**: enabled at `/h2-console` (development only)

### Production Database Setup

For production deployment, replace H2 with MySQL or PostgreSQL:

1. Change `spring.datasource.url` to JDBC URL for target database
2. Update `spring.datasource.username` and `spring.datasource.password`
3. Ensure Flyway migration SQL is compatible with target dialect
4. Update `spring.jpa.properties.hibernate.dialect` to target dialect
5. Disable H2 console: `spring.h2.console.enabled: false`

---

## 7. Configuration

### application.yml (Key Settings)

```yaml
# Application
spring:
  application:
    name: medicore-hospital-management

# Database
spring:
  datasource:
    url: jdbc:h2:mem:medicoredb;DB_CLOSE_DELAY=-1
    username: sa
    password:
    driver-class-name: org.h2.Driver

# JPA / Hibernate
spring:
  jpa:
    hibernate:
      ddl-auto: validate  # validate only
    show-sql: false
    properties:
      hibernate:
        format_sql: true
        dialect: org.hibernate.dialect.H2Dialect

# Flyway
spring:
  flyway:
    enabled: true  # Critical: was false, caused cold-start failure

# Server
server:
  port: ${PORT:8081}  # Environment variable override

# CORS origins (configured in CorsConfig.java, not here)
# Allowed: http://localhost:5173, http://localhost:3000, http://localhost:8080

# Logging
logging:
  level:
    com.medicore: INFO
    org.springframework.web: DEBUG
    org.hibernate.SQL: DEBUG

# SpringDoc (OpenAPI/Swagger)
springdoc:
  api-docs:
    path: /api-docs
  swagger-ui:
    path: /swagger-ui.html
```

### Environment Variables

| Variable | Default | Description |
|----------|---------|-------------|
| `PORT` | `8081` | Backend server port |
| `VITE_API_URL` | `http://localhost:8081/api/v1` | Frontend API base URL |

### CORS Configuration (`CorsConfig.java`)

Located at `backend/src/main/java/com/medicore/config/CorsConfig.java`:

- Implements `WebMvcConfigurer`
- Uses `addCorsMappings()` (preferred over `CorsConfigurationSource` bean)
- Mapping: `/api/**` (targeted, not broad `/**`)
- Origins: `http://localhost:5173`, `http://localhost:3000`, `http://localhost:8080`
- Methods: `GET, POST, PUT, DELETE, PATCH, OPTIONS`
- Headers: `*`
- Credentials: `true`
- Max-Age: `3600` (1 hour cache for preflight)

**For production:** Restrict `allowedOrigins` to the production frontend domain only. Remove `localhost` origins.

---

## 8. Testing Strategy

### Backend Testing (53 tests)

All tests are `@WebMvcTest` + `@MockBean` configuration, focusing on controller-layer verification with mocked services.

**Test Structure:**
- Each module has dedicated test class
- Uses MockMvc for HTTP-level testing
- Uses BDDMockito (`willReturnWith`, `given`, `then`)
- Tests CRUD operations, search/filter endpoints, pagination

**Fixed Issues:**
- `InvalidUseOfMatchersException`: All wrapped raw strings in `eq()` matcher
  - Example: `given(doctorService.filterBySpecialization(eq("Cardiology"), any(Pageable.class)))`
- StaffController endpoint paths: Updated from `/filter/designation` → `/designation`
- Type mismatches in `PatientControllerTest` & `LabFacilityControllerTest`: String vs enum (`Sex`, `AdmissionStatus`), LocalDate conversion

**Test Count per Module:**
- Patients: ~10 tests
- Doctors: ~10 tests
- Staff: ~10 tests
- Medicines: ~10 tests
- Facilities: ~10 tests
- Lab Facilities: ~3 tests

**Running Tests:**
```bash
cd backend
mvn clean test  # Run all 53 tests

# Run specific test
mvn test -Dtest=PatientControllerTest

# Compile only (no tests)
mvn compile
```

### Frontend Testing

- **TypeScript**: `npx tsc --noEmit` → 0 errors
- **ESLint**: `npm run lint` → 0 errors (4 previously fixed), 19 warnings (non-blocking `@typescript-eslint/no-explicit-any`)
- **Production build**: `npm run build` → succeeds

### Test Verification Status

| Verification Item | Status |
|------------------|--------|
| Backend compilation | ✅ PASS |
| Backend tests (53/53) | ✅ PASS |
| Frontend type check | ✅ PASS |
| Frontend build | ✅ PASS |
| CORS preflight | ✅ PASS |
| DB connectivity | ✅ PASS |
| Integration tests | ⚠️ PARTIAL (53 @WebMvcTest only) |
| E2E browser tests | ⚠️ NOT FOUND |

---

## 9. Security

### Current Posture ⚠️ **Weak**

The system lacks authentication and authorization entirely. All 6 module endpoints are publicly accessible with zero access control.

### Identified Vulnerabilities

| Severity | Finding | Recommendation |
|----------|---------|----------------|
| **CRITICAL** | No authentication | Implement Spring Security with JWT/session-based auth + RBAC |
| **HIGH** | Permissive CORS | Restrict to production domain only in prod; keep explicit origins in dev |
| **MEDIUM** | Inconsistent input validation | Enforce `@Valid` on all controller request bodies |
| **LOW** | Error message leakage | Implement global `@ControllerAdvice` for consistent error handling |

### Strengths (Verified)

| Area | Status | Notes |
|------|--------|-------|
| SQL Injection | ✅ Protected | Repositories use parameterized JPA queries, no dynamic SQL concatenation |
| Seed Data | ✅ Verified safe | `V2__seed_data.sql` contains only synthetic generic records (PAT001-6, DOC001-6, etc.) |
| CORS (dev) | ✅ Configured | Explicit origins, not wildcard; credentials supported with explicit origins |

### Security Recommendations (for Production)

1. **Add Spring Security** with JWT or session-based authentication
2. **Role-Based Access Control (RBAC)**: Define roles (ADMIN, DOCTOR, STAFF) and restrict API access
3. **Audit Logging**: Log critical operations (delete, salary updates)
4. **Environment Variables**: Manage secrets via env vars or secret manager (not hardcoded)
5. **HTTPS**: Serve over HTTPS in production
6. **Restrict CORS**: Production origins only, remove localhost entries
7. **Global Error Handling**: Consistent `@ControllerAdvice` for user-friendly errors

### Security Constraints

- **Do not expose real patient data** in demo data, logs, screenshots, or seed files — strictly enforced
- Seed data review confirmed: only generic synthetic records, no PHI (Protected Health Information)
- No passwords stored in plain text (none implemented yet)
- No `.env` files committed to repository

---

## 10. Known Issues & Workarounds

### Resolved Issues

| Issue | Fix | Status |
|-------|-----|--------|
| Flyway disabled → cold-start failure | `spring.flyway.enabled: true` in `application.yml` | ✅ Fixed |
| Mockito `InvalidUseOfMatchersException` | Wrapped strings in `eq()` in `given()` calls | ✅ Fixed (6 test files) |
| StaffController endpoint mismatch | Updated tests from `/filter/designation` → `/designation`, `/filter/department` → `/department` | ✅ Fixed |
| 4 ESLint unused-import errors | Removed `Staff`, `PageResponse` from `useApi.ts`; `useMemo`, `ChevronDown` from `DoctorsPage.tsx` | ✅ Fixed |
| CORS configuration broken | Implemented `WebMvcConfigurer.addCorsMappings()`, fixed varargs, narrowed mapping | ✅ Fixed |

### Remaining Issues (Non-Blocking)

| Issue | Impact | Notes |
|-------|--------|-------|
| 19 `@typescript-eslint/no-explicit-any` warnings | Low — non-blocking | Would require broader TypeScript refactoring |
| Frontend type mismatches (BigDecimal → number) | Low | JSON serialization gap, not runtime error |
| No authentication implemented | Medium | All endpoints open; add Spring Security for production |
| Permissive CORS for production | Medium | Keep explicit origins for dev; restrict for prod |
| H2 in-memory database | Medium | Data lost on app restart; use persistent DB for production |
| E2E tests not automated | Low | Manual browser walkthrough recommended |

### Type Mismatch Workarounds

**Backend → Frontend type gaps:**

1. **`sex` field**: Backend returns `"MALE"`/`"FEMALE"` strings; frontend Typescript interface uses enum. Workaround: Parse string to enum on frontend or use string type.

2. **`price`/`salary` fields**: Backend `BigDecimal`; frontend `number`. Workaround: Ensure Jackson serialization config, or parse on frontend.

3. **`expiryDate`**: Backend `String` with no format constraint. Workaround: Enforce `YYYY-MM-DD` format in backend DTO validation.

---

## 11. Build & Deployment

### Backend Build

```bash
cd backend

# Compile (no tests)
mvn compile

# Run all tests
mvn test

# Full build with tests
mvn clean package

# Produces: target/hospital-management-system-1.0.0.jar
# Executable Spring Boot fat jar
```

**Output:** `backend/target/hospital-management-system-1.0.0.jar`

### Frontend Build

```bash
cd frontend

# Install dependencies
npm install

# Development build with hot reload
npm run dev

# Production build
npm run build

# Output: dist/index.html, dist/assets/*.css, dist/assets/*.js
# gzipped JS: ~151.71 kB
```

**Output:** `frontend/dist/` with static assets

### Production Deployment

1. **Backend**: Deploy the jar to server with Java 21 runtime
   ```bash
   java -jar target/hospital-management-system-1.0.0.jar
   # Or: java -jar -Dserver.port=8080 target/hospital-management-system-1.0.0.jar
   ```

2. **Frontend**: Serve `dist/` folder from static file server (Nginx, CDN, etc.)

3. **Database**: Configure MySQL/PostgreSQL connection in `application.yml`
   - Update `spring.datasource.url`, `username`, `password`
   - Ensure Flyway can apply migrations to target database
   - Update `spring.jpa.properties.hibernate.dialect`

4. **CORS**: Update `CorsConfig.java` to allow only production frontend domain

5. **HTTPS**: Terminate SSL at reverse proxy or load balancer

### Health Checks

Backend provides Actuator endpoints:
- `GET /actuator/health` — Basic health check
- `GET /actuator/health?details=true` — Detailed info (DB, disk, etc.)
- `GET /actuator/metrics` — Custom metrics

---

## 12. Development Commands Summary

### Backend Commands

```bash
cd C:/Users/ARYAN/Desktop/HealthTrack/backend

# Compile
mvn compile

# Run tests
mvn test

# Full build
mvn clean package

# Run Spring Boot app
mvn spring-boot:run

# Specific test
mvn test -Dtest=PatientControllerTest

# Checkstyle/verification
mvn validate
```

### Frontend Commands

```bash
cd C:/Users/ARYAN/Desktop/HealthTrack/frontend

# Install dependencies
npm install

# Start development server (port 5173)
npm run dev

# Production build
npm run build

# Lint check
npm run lint

# TypeScript check
npx tsc --noEmit

# Preview production build
npx serve dist
```

### Combined Development Workflow

```bash
# Terminal 1: Backend
cd backend
mvn spring-boot:run
# App available at http://localhost:8081

# Terminal 2: Frontend
cd frontend
npm run dev
# App available at http://localhost:5173

# Terminal 3: Tests (optional)
cd backend
mvn test
# All 53 tests pass
```

### Directory Navigation

```
C:.
├── HealthTrack/          # Root project
│   ├── backend/          # Spring Boot backend
│   ├── frontend/         # React + TypeScript frontend
│   └── docs/             # Documentation files
│       ├── FINAL_PROJECT_VERIFICATION.md
│       ├── API_INTEGRATION_REPORT.md
│       ├── SECURITY_AUDIT_REPORT.md
│       ├── FEATURE_AUDIT.md
│       └── ARCHITECTURE.md
├── PRD.md                # Product requirements
└── README.md             # This file (root-level overview)
```

---

## appendices

### Entity Summary Table

| Entity | Package | Table | Key Fields |
|--------|---------|-------|-----------|
| Patient | `com.medicore.entity.Patient` | `patients` | id, patientCode, name, disease, sex, age, admissionStatus |
| Doctor | `com.medicore.entity.Doctor` | `doctors` | id, doctorCode, name, specialization, sex, qualification |
| Staff | `com.medicore.entity.Staff` | `staff` | id, staffCode, name, designation, department, salary |
| Facility | `com.medicore.entity.Facility` | `facilities` | id, facilityCode, name, location, capacity, availableBeds |
| LabFacility | `com.medicore.entity.LabFacility` | `lab_facilities` | id, facilityCode, name, location, capacity, availableBeds |
| Medicine | `com.medicore.entity.Medicine` | `medicines` | id, medicineName, category, price, expiryDate, inventory |

### API Method Summary

| Operation | Endpoint | HTTP Method |
|-----------|----------|-------------|
| List patients | `/api/v1/patients` | GET |
| Create patient | `/api/v1/patients` | POST |
| Get patient by ID | `/api/v1/patients/{id}` | GET |
| Update patient | `/api/v1/patients/{id}` | PUT |
| Delete patient | `/api/v1/patients/{id}` | DELETE |
| Search patients | `/api/v1/patients/search` | GET |
| List doctors | `/api/v1/doctors` | GET |
| Create doctor | `/api/v1/doctors` | POST |
| Get doctor by ID | `/api/v1/doctors/{id}` | GET |
| Update doctor | `/api/v1/doctors/{id}` | PUT |
| Delete doctor | `/api/v1/doctors/{id}` | DELETE |
| Search doctors | `/api/v1/doctors/search` | GET |
| Filter doctors by specialization | `/api/v1/doctors/specialization` | GET |
| List distinct specializations | `/api/v1/doctors/specializations` | GET |
| List staff | `/api/v1/staff` | GET |
| Create staff | `/api/v1/staff` | POST |
| Get staff by ID | `/api/v1/staff/{id}` | GET |
| Update staff | `/api/v1/staff/{id}` | PUT |
| Delete staff | `/api/v1/staff/{id}` | DELETE |
| List distinct designations | `/api/v1/staff/designation` | GET |
| List distinct departments | `/api/v1/staff/department` | GET |
| Search staff | `/api/v1/staff/search` | GET |
| List medicines | `/api/v1/medicines` | GET |
| Create medicine | `/api/v1/medicines` | POST |
| Get medicine by ID | `/api/v1/medicines/{id}` | GET |
| Update medicine | `/api/v1/medicines/{id}` | PUT |
| Delete medicine | `/api/v1/medicines/{id}` | DELETE |
| Search medicines | `/api/v1/medicines/search` | GET |
| Filter medicines by category | `/api/v1/medicines/by-category` | GET |
| Low stock medicines | `/api/v1/medicines/low-stock` | GET |
| Expiring soon medicines | `/api/v1/medicines/expiring-soon` | GET |
| List facilities | `/api/v1/facilities` | GET |
| Create facility | `/api/v1/facilities` | POST |
| Get facility by ID | `/api/v1/facilities/{id}` | GET |
| Update facility | `/api/v1/facilities/{id}` | PUT |
| Delete facility | `/api/v1/facilities/{id}` | DELETE |
| Search facilities | `/api/v1/facilities/search` | GET |
| Filter facilities by location | `/api/v1/facilities/by-location` | GET |
| List lab facilities | `/api/v1/lab-facilities` | GET |
| Create lab facility | `/api/v1/lab-facilities` | POST |
| Get lab facility by ID | `/api/v1/lab-facilities/{id}` | GET |
| Delete lab facility | `/api/v1/lab-facilities/{id}` | DELETE |
| Search lab facilities | `/api/v1/lab-facilities/search` | GET |
| Dashboard summary | `/api/v1/dashboard/summary` | GET |

### Changelog (Recent Fixes)

| Date | Change | File(s) |
|------|--------|---------|
| 2026-12-27 | Flyway enabled: `flyway.enabled: true` | `backend/src/main/resources/application.yml` |
| 2026-12-27 | ESLint 4 errors fixed | `frontend/src/hooks/useApi.ts`, `frontend/src/pages/DoctorsPage.tsx` |
| 2026-12-27 | Mockito `InvalidUseOfMatchersException` fixed | 6 controller test files |
| 2026-12-27 | StaffController path mismatch fixed | `StaffControllerTest.java`, test request paths |
| 2026-12-27 | CORS configuration fixed | `CorsConfig.java` — WebMvcConfigurer, varargs, `/api/**` mapping |
| 2026-12-27 | Project documentation created | `README.md`, `PROJECT_DOCUMENTATION.md` |

---

**End of Documentation**