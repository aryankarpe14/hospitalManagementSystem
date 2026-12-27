# Architecture Document — MediCore Hospital Management System

**Document Status:** Proposed target architecture  
**Date:** 2026-12-16  
**Version:** 1.0

---

## 1. Architecture Overview

### 1.1 Current State
- **Type:** Monolithic Java Swing/CLI application
- **Data:** In-memory arrays (no persistence)
- **UI:** Swing JFrame dialogs + console output
- **Build:** Manual `javac` compilation

### 1.2 Target State
- **Type:** Full-stack web application (Backend + Frontend)
- **Backend:** Spring Boot 3.x REST API with Spring Data JPA
- **Frontend:** React 18 + TypeScript + Vite
- **Database:** MySQL 8.0 (production), H2 (development/testing)
- **API:** RESTful with OpenAPI/Swagger documentation
- **Auth:** Spring Security + JWT (planned)

---

## 2. Backend Architecture

### 2.1 Technology Stack

| Component | Technology | Version |
|-----------|------------|---------|
| Framework | Spring Boot | 3.2.x |
| Language | Java | 21 (LTS) |
| ORM | Spring Data JPA / Hibernate | 6.x |
| Database | MySQL | 8.0 |
| Migration | Flyway | 10.x |
| Validation | Bean Validation (Hibernate Validator) | 8.x |
| API Docs | Springdoc OpenAPI | 2.x |
| Security | Spring Security + JWT | 6.x |
| Build | Maven | 3.9.x |
| Testing | JUnit 5, Mockito, Testcontainers | Latest |

### 2.2 Layered Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                      Presentation Layer                      │
│  REST Controllers → DTOs → JSON Serialization                │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                       Service Layer                          │
│  Business Logic, Validation, Transactions, Mapping          │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                      Repository Layer                        │
│  Spring Data JPA Repositories → Query Methods               │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                       Domain Layer                           │
│  JPA Entities → Database Tables                             │
└─────────────────────────────────────────────────────────────┘
```

### 2.3 Package Structure

```
com.medicore
├── HospitalManagementApplication.java
├── config/
│   ├── DatabaseConfig.java
│   ├── CorsConfig.java
│   ├── OpenApiConfig.java
│   ├── SecurityConfig.java
│   └── JwtConfig.java
├── controller/
│   ├── PatientController.java
│   ├── DoctorController.java
│   ├── StaffController.java
│   ├── MedicineController.java
│   ├── LabFacilityController.java
│   ├── FacilityController.java
│   └── DashboardController.java
├── dto/
│   ├── request/
│   │   ├── PatientRequest.java
│   │   ├── DoctorRequest.java
│   │   ├── StaffRequest.java
│   │   ├── MedicineRequest.java
│   │   ├── LabFacilityRequest.java
│   │   └── FacilityRequest.java
│   ├── response/
│   │   ├── PatientResponse.java
│   │   ├── DoctorResponse.java
│   │   ├── StaffResponse.java
│   │   ├── MedicineResponse.java
│   │   ├── LabFacilityResponse.java
│   │   ├── FacilityResponse.java
│   │   ├── DashboardSummaryResponse.java
│   │   └── PageResponse.java
│   └── mapper/
│       ├── PatientMapper.java
│       ├── DoctorMapper.java
│       ├── StaffMapper.java
│       ├── MedicineMapper.java
│       ├── LabFacilityMapper.java
│       └── FacilityMapper.java
├── entity/
│   ├── Patient.java
│   ├── Doctor.java
│   ├── Staff.java
│   ├── Medicine.java
│   ├── LabFacility.java
│   └── Facility.java
├── exception/
│   ├── ResourceNotFoundException.java
│   ├── DuplicateResourceException.java
│   ├── ValidationException.java
│   ├── GlobalExceptionHandler.java
│   └── ErrorResponse.java
├── repository/
│   ├── PatientRepository.java
│   ├── DoctorRepository.java
│   ├── StaffRepository.java
│   ├── MedicineRepository.java
│   ├── LabFacilityRepository.java
│   └── FacilityRepository.java
├── service/
│   ├── PatientService.java
│   ├── DoctorService.java
│   ├── StaffService.java
│   ├── MedicineService.java
│   ├── LabFacilityService.java
│   ├── FacilityService.java
│   └── DashboardService.java
└── util/
    ├── ValidationUtils.java
    └── DateUtils.java
```

### 2.4 Entity Design (JPA)

#### Patient
```java
@Entity
@Table(name = "patients")
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 20)
    private String patientId;  // Business ID from original
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(length = 200)
    private String disease;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Sex sex;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "admission_status", nullable = false, length = 20)
    private AdmissionStatus admissionStatus;
    
    @Column(nullable = false)
    private Integer age;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
```

#### Doctor
```java
@Entity
@Table(name = "doctors")
public class Doctor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 20)
    private String doctorId;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(name = "specialization", length = 100)
    private String specialization;
    
    @Column(name = "appointment_hours", length = 50)
    private String appointmentHours;
    
    @Column(name = "qualification", length = 200)
    private String qualification;
    
    @Column(name = "room_no")
    private Integer roomNo;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
```

#### Staff
```java
@Entity
@Table(name = "staff")
public class Staff {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 20)
    private String staffId;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(name = "designation", length = 50)
    private String designation;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Sex sex;
    
    @Column(nullable = false)
    private Integer salary;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
```

#### Medicine
```java
@Entity
@Table(name = "medicines")
public class Medicine {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @Column(name = "company", length = 100)
    private String company;
    
    @Column(name = "expiry_date", length = 20)
    private String expiryDate;  // Keep as string for flexibility
    
    @Column(nullable = false)
    private Integer cost;
    
    @Column(nullable = false)
    private Integer quantity;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
```

#### LabFacility
```java
@Entity
@Table(name = "lab_facilities")
public class LabFacility {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String facility;
    
    @Column(nullable = false)
    private Integer cost;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
```

#### Facility
```java
@Entity
@Table(name = "facilities")
public class Facility {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 100)
    private String name;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
```

### 2.5 Enums

```java
public enum Sex {
    MALE, FEMALE, OTHER
}

public enum AdmissionStatus {
    ADMITTED, DISCHARGED, OUTPATIENT, EMERGENCY
}

public enum StaffDesignation {
    NURSE, WORKER, SECURITY, ADMINISTRATOR, TECHNICIAN
}
```

### 2.6 API Endpoints

#### Patients
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/patients` | List patients (paginated, searchable, filterable) |
| GET | `/api/patients/{id}` | Get patient by ID |
| POST | `/api/patients` | Create patient |
| PUT | `/api/patients/{id}` | Update patient |
| DELETE | `/api/patients/{id}` | Delete patient (soft delete preferred) |
| GET | `/api/patients/search` | Advanced search |

#### Doctors
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/doctors` | List doctors (paginated, searchable, filterable) |
| GET | `/api/doctors/{id}` | Get doctor by ID |
| POST | `/api/doctors` | Create doctor |
| PUT | `/api/doctors/{id}` | Update doctor |
| DELETE | `/api/doctors/{id}` | Delete doctor |
| GET | `/api/doctors/specialization/{spec}` | Filter by specialization |

#### Staff
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/staff` | List staff (paginated, searchable, filterable) |
| GET | `/api/staff/{id}` | Get staff by ID |
| POST | `/api/staff` | Create staff |
| PUT | `/api/staff/{id}` | Update staff |
| DELETE | `/api/staff/{id}` | Delete staff |
| GET | `/api/staff/designation/{desg}` | Filter by designation |

#### Medicines
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/medicines` | List medicines (paginated, searchable, filterable) |
| GET | `/api/medicines/{id}` | Get medicine by ID |
| POST | `/api/medicines` | Create medicine |
| PUT | `/api/medicines/{id}` | Update medicine |
| DELETE | `/api/medicines/{id}` | Delete medicine |
| GET | `/api/medicines/low-stock` | Get low stock medicines |
| GET | `/api/medicines/expiring-soon` | Get expiring medicines |

#### Lab Facilities
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/lab-facilities` | List lab facilities |
| GET | `/api/lab-facilities/{id}` | Get lab facility by ID |
| POST | `/api/lab-facilities` | Create lab facility |
| PUT | `/api/lab-facilities/{id}` | Update lab facility |
| DELETE | `/api/lab-facilities/{id}` | Delete lab facility |

#### Facilities
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/facilities` | List facilities |
| GET | `/api/facilities/{id}` | Get facility by ID |
| POST | `/api/facilities` | Create facility |
| PUT | `/api/facilities/{id}` | Update facility |
| DELETE | `/api/facilities/{id}` | Delete facility |

#### Dashboard
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/dashboard/summary` | Get dashboard KPIs |
| GET | `/api/dashboard/patients-by-status` | Patient distribution |
| GET | `/api/dashboard/medicine-stock` | Medicine stock levels |
| GET | `/api/dashboard/recent-activity` | Recent activity feed |

---

## 3. Frontend Architecture

### 3.1 Technology Stack

| Component | Technology | Version |
|-----------|------------|---------|
| Framework | React | 18.x |
| Language | TypeScript | 5.x |
| Build Tool | Vite | 5.x |
| Styling | Tailwind CSS | 3.x |
| Routing | React Router | 6.x |
| State Management | TanStack Query (React Query) | 5.x |
| Forms | React Hook Form + Zod | Latest |
| Charts | Recharts | 2.x |
| Animations | Framer Motion | 11.x |
| Icons | Lucide React | Latest |
| Notifications | Sonner / React Hot Toast | Latest |
| Date Handling | date-fns | 3.x |
| HTTP Client | Axios / Fetch (with TanStack Query) | Latest |

### 3.2 Project Structure

```
frontend/
├── public/
│   └── vite.svg
├── src/
│   ├── assets/              # Static assets
│   ├── components/          # Reusable UI components
│   │   ├── ui/              # Base UI components (Button, Input, Card, etc.)
│   │   ├── layout/          # Layout components (Sidebar, Header, Footer)
│   │   ├── data-display/    # Tables, Charts, Stats Cards
│   │   ├── forms/           # Form components
│   │   └── feedback/        # Toast, Modal, Alert, Skeleton
│   ├── features/            # Feature-specific components
│   │   ├── patients/
│   │   ├── doctors/
│   │   ├── staff/
│   │   ├── medicines/
│   │   ├── lab-facilities/
│   │   ├── facilities/
│   │   └── dashboard/
│   ├── hooks/               # Custom React hooks
│   │   ├── useApi.ts
│   │   ├── useDebounce.ts
│   │   └── useLocalStorage.ts
│   ├── layouts/             # Page layouts
│   │   ├── MainLayout.tsx
│   │   └── AuthLayout.tsx
│   ├── pages/               # Page components
│   │   ├── Dashboard.tsx
│   │   ├── Patients.tsx
│   │   ├── PatientDetail.tsx
│   │   ├── Doctors.tsx
│   │   ├── Staff.tsx
│   │   ├── Medicines.tsx
│   │   ├── LabFacilities.tsx
│   │   ├── Facilities.tsx
│   │   └── Settings.tsx
│   ├── services/            # API services
│   │   ├── api.ts           # Axios instance
│   │   ├── patients.ts
│   │   ├── doctors.ts
│   │   ├── staff.ts
│   │   ├── medicines.ts
│   │   ├── labFacilities.ts
│   │   ├── facilities.ts
│   │   └── dashboard.ts
│   ├── types/               # TypeScript types
│   │   ├── api.ts
│   │   ├── patient.ts
│   │   ├── doctor.ts
│   │   ├── staff.ts
│   │   ├── medicine.ts
│   │   ├── labFacility.ts
│   │   ├── facility.ts
│   │   └── dashboard.ts
│   ├── utils/               # Utility functions
│   │   ├── formatters.ts
│   │   ├── validators.ts
│   │   └── constants.ts
│   ├── styles/              # Global styles
│   │   ├── globals.css
│   │   └── tailwind.css
│   ├── App.tsx
│   ├── main.tsx
│   └── vite-env.d.ts
├── index.html
├── package.json
├── tsconfig.json
├── tsconfig.node.json
├── vite.config.ts
├── tailwind.config.js
├── postcss.config.js
└── .env.example
```

### 3.3 Design System

#### Color Palette (Healthcare Theme)
```css
/* Primary - Deep Navy/Blue */
--color-primary-50: #eff6ff;
--color-primary-100: #dbeafe;
--color-primary-500: #3b82f6;
--color-primary-600: #2563eb;
--color-primary-700: #1d4ed8;
--color-primary-800: #1e3a8a;  /* Main brand */
--color-primary-900: #172554;

/* Accent - Teal/Cyan */
--color-accent-50: #f0fdfa;
--color-accent-100: #ccfbf1;
--color-accent-500: #14b8a6;
--color-accent-600: #0d9488;
--color-accent-700: #0f766e;

/* Neutral */
--color-neutral-50: #fafafa;
--color-neutral-100: #f5f5f5;
--color-neutral-200: #e5e5e5;
--color-neutral-500: #737373;
--color-neutral-700: #404040;
--color-neutral-900: #171717;

/* Semantic */
--color-success: #10b981;
--color-warning: #f59e0b;
--color-error: #ef4444;
--color-info: #3b82f6;
```

#### Typography
- **Font Family:** Inter (primary), JetBrains Mono (code)
- **Scale:** Tailwind default with custom adjustments

#### Spacing
- **Base Unit:** 4px (Tailwind default)
- **Consistent scale:** 0, 1, 2, 3, 4, 5, 6, 8, 10, 12, 16, 20, 24, 32

#### Shadows (Layered Depth)
```css
--shadow-sm: 0 1px 2px 0 rgb(0 0 0 / 0.05);
--shadow-md: 0 4px 6px -1px rgb(0 0 0 / 0.1), 0 2px 4px -2px rgb(0 0 0 / 0.1);
--shadow-lg: 0 10px 15px -3px rgb(0 0 0 / 0.1), 0 4px 6px -4px rgb(0 0 0 / 0.1);
--shadow-xl: 0 20px 25px -5px rgb(0 0 0 / 0.1), 0 8px 10px -6px rgb(0 0 0 / 0.1);
--shadow-glass: 0 8px 32px 0 rgba(31, 38, 135, 0.15);
```

#### Glassmorphism
```css
.glass {
  background: rgba(255, 255, 255, 0.7);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.3);
}

.glass-dark {
  background: rgba(30, 58, 138, 0.7);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(59, 130, 246, 0.2);
}
```

### 3.4 Component Architecture

#### Base UI Components
| Component | Description |
|-----------|-------------|
| `Button` | Variants: primary, secondary, outline, ghost, danger |
| `Input` | With label, error, hint, icon support |
| `Select` | Searchable, multi-select option |
| `Card` | Glassmorphism variant, hover effects |
| `Table` | Sortable, paginated, row selection, responsive |
| `Modal` | Framer Motion animations, focus trap |
| `Drawer` | Mobile-friendly side panel |
| `Toast` | Success, error, warning, info |
| `Skeleton` | Loading placeholders |
| `Badge` | Status indicators |
| `Avatar` | User/entity avatars |
| `Tabs` | Animated tab switching |
| `Dropdown` | Menu, select trigger |

#### Layout Components
| Component | Description |
|-----------|-------------|
| `Sidebar` | Collapsible, responsive, icon + label |
| `Header` | Page title, breadcrumbs, search, notifications, profile |
| `MainLayout` | Sidebar + Header + Content area |
| `PageHeader` | Title, description, actions |

#### Data Display
| Component | Description |
|-----------|-------------|
| `StatCard` | KPI with icon, value, trend, link |
| `ChartCard` | Wrapper for Recharts with consistent styling |
| `DataTable` | Generic table with columns config |
| `EmptyState` | Illustration, message, action button |
| `ErrorState` | Error message, retry action |

---

## 4. Database Design

### 4.1 MySQL Schema (Flyway Migration)

```sql
-- V1__init.sql
CREATE DATABASE IF NOT EXISTS medicore_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE medicore_db;

-- Patients
CREATE TABLE patients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    patient_id VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    disease VARCHAR(200),
    sex ENUM('MALE', 'FEMALE', 'OTHER') NOT NULL,
    admission_status ENUM('ADMITTED', 'DISCHARGED', 'OUTPATIENT', 'EMERGENCY') NOT NULL,
    age INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_patient_id (patient_id),
    INDEX idx_name (name),
    INDEX idx_admission_status (admission_status)
);

-- Doctors
CREATE TABLE doctors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    doctor_id VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100),
    appointment_hours VARCHAR(50),
    qualification VARCHAR(200),
    room_no INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_doctor_id (doctor_id),
    INDEX idx_specialization (specialization)
);

-- Staff
CREATE TABLE staff (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    staff_id VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    designation VARCHAR(50) NOT NULL,
    sex ENUM('MALE', 'FEMALE', 'OTHER') NOT NULL,
    salary INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_staff_id (staff_id),
    INDEX idx_designation (designation)
);

-- Medicines
CREATE TABLE medicines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    company VARCHAR(100),
    expiry_date VARCHAR(20),
    cost INT NOT NULL,
    quantity INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_name (name),
    INDEX idx_expiry_date (expiry_date)
);

-- Lab Facilities
CREATE TABLE lab_facilities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    facility VARCHAR(100) NOT NULL,
    cost INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Facilities
CREATE TABLE facilities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

### 4.2 Seed Data (V2__seed_data.sql)
```sql
-- Insert pre-seeded data from CLI version
INSERT INTO doctors (doctor_id, name, specialization, appointment_hours, qualification, room_no) VALUES
('21', 'Dr. Ghanendra', 'ENT', '5-11AM', 'MBBS,MD', 17),
('32', 'Dr. Vikram', 'Physician', '10-3AM', 'MBBS,MD', 45),
('17', 'Dr. Rekha', 'Surgeon', '8-2AM', 'BDM', 8),
('33', 'Dr. Pramod', 'Artho', '10-4PM', 'MBBS,MS', 40);

INSERT INTO patients (patient_id, name, disease, sex, admission_status, age) VALUES
('12', 'Pankaj', 'Cancer', 'MALE', 'ADMITTED', 30),
('13', 'Sumit', 'Cold', 'MALE', 'ADMITTED', 23),
('14', 'Alok', 'Malaria', 'MALE', 'ADMITTED', 45),
('15', 'Ravi', 'Diabetes', 'MALE', 'ADMITTED', 25);

INSERT INTO medicines (name, company, expiry_date, cost, quantity) VALUES
('Corex', 'Cino pvt', '2025-09-05', 55, 8),
('Nytra', 'Ace pvt', '2025-04-04', 500, 5),
('Brufa', 'Reckitt', '2025-12-07', 50, 56),
('Pride', 'DDF pvt', '2025-12-04', 1100, 100);

INSERT INTO lab_facilities (facility, cost) VALUES
('X-ray', 800),
('CT Scan', 1200),
('MRI Scan', 500),
('Blood Bank', 50);

INSERT INTO facilities (name) VALUES
('Ambulance'),
('Admit Facility'),
('Canteen'),
('Emergency');

INSERT INTO staff (staff_id, name, designation, sex, salary) VALUES
('22', 'Prakash', 'Worker', 'MALE', 5000),
('23', 'Komal', 'Nurse', 'FEMALE', 2000),
('24', 'Raju', 'Worker', 'MALE', 5000),
('25', 'Rani', 'Nurse', 'FEMALE', 20000);
```

---

## 5. Integration & Communication

### 5.1 API Communication
- **Protocol:** HTTPS (production), HTTP (development)
- **Format:** JSON
- **Base URL:** Configurable via environment variable (`VITE_API_BASE_URL`)
- **Development Proxy:** Vite proxy to `http://localhost:8080`

### 5.2 CORS Configuration
```java
@Configuration
public class CorsConfig {
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173", "http://localhost:3000"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);
        UrlBasedCorsSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
```

### 5.3 Error Handling Format
```json
{
  "timestamp": "2026-12-16T10:30:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/patients",
  "validationErrors": [
    {"field": "name", "message": "Name is required"},
    {"field": "age", "message": "Age must be positive"}
  ]
}
```

---

## 6. Security Considerations

### 6.1 Authentication (Phase 2+)
- **JWT-based stateless authentication**
- **Access Token:** 15 min expiry
- **Refresh Token:** 7 days, stored in HttpOnly cookie
- **Password Hashing:** BCrypt (strength 12)

### 6.2 Authorization (Phase 2+)
| Role | Permissions |
|------|-------------|
| ADMIN | Full access to all modules, user management |
| RECEPTIONIST | Patients (CRUD), Appointments, Facilities (read) |
| DOCTOR | Patients (read assigned), Own profile |
| STAFF | Limited to assigned module |

### 6.3 Data Protection
- No sensitive data in logs
- PII encryption at rest (future)
- HTTPS enforced in production
- Input validation on all endpoints
- Rate limiting on auth endpoints

---

## 7. Testing Strategy

### 7.1 Backend Testing
| Level | Tools | Coverage Target |
|-------|-------|-----------------|
| Unit | JUnit 5, Mockito | 80%+ service layer |
| Integration | Spring Boot Test, Testcontainers | All repositories, controllers |
| Contract | Spring Cloud Contract | API contracts |

### 7.2 Frontend Testing
| Level | Tools | Coverage Target |
|-------|-------|-----------------|
| Unit | Vitest, React Testing Library | 70%+ components |
| E2E | Playwright | Critical user flows |
| Visual | Storybook + Chromatic | UI components |

---

## 8. Deployment Architecture

### 8.1 Development
```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│  Frontend   │────▶│   Backend   │────▶│  Database   │
│  (Vite)     │     │  (Spring)   │     │  (MySQL)    │
│  :5173      │     │  :8080      │     │  :3306      │
└─────────────┘     └─────────────┘     └─────────────┘
```

### 8.2 Production (Future)
```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│   Nginx     │────▶│  Backend    │────▶│  Database   │
│  (Static)   │     │  (Docker)   │     │  (Managed)  │
│  :80/443    │     │  :8080      │     │  :3306      │
└─────────────┘     └─────────────┘     └─────────────┘
       │                   │
       ▼                   ▼
  ┌─────────┐         ┌─────────┐
  │  CDN    │         │ Redis   │
  │ (Assets)│         │ (Cache) │
  └─────────┘         └─────────┘
```

---

## 9. Configuration Management

### 9.1 Backend (`application.yml`)
```yaml
spring:
  application:
    name: medicore
  datasource:
    url: ${DB_URL:jdbc:mysql://localhost:3306/medicore_db}
    username: ${DB_USERNAME:root}
    password: ${DB_PASSWORD:}
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: ${SHOW_SQL:false}
    properties:
      hibernate:
        format_sql: true
  flyway:
    enabled: true
    locations: classpath:db/migration

server:
  port: ${PORT:8080}
  servlet:
    context-path: /api

logging:
  level:
    com.medicore: DEBUG
    org.springframework.web: DEBUG
```

### 9.2 Frontend (`.env`)
```env
VITE_API_BASE_URL=http://localhost:8080/api
VITE_APP_NAME=MediCore
VITE_APP_VERSION=1.0.0
```

---

## 10. Migration Strategy from Existing Code

### 10.1 Preservation Plan
1. **Keep original source files** in `legacy/` folder for reference
2. **Map Swing model fields** → JPA entities (preserve field names where possible)
3. **Port validation logic** from Swing dialogs → Bean Validation annotations
4. **Migrate CLI seed data** → Flyway seed migration
5. **Document all behavioral differences** in `FEATURE_AUDIT.md`

### 10.2 Field Mapping (Swing → JPA)

| Swing Field | JPA Field | Notes |
|-------------|-----------|-------|
| `Staff.id` | `staffId` | Business ID, separate from DB `id` |
| `Doctor.id` | `doctorId` | Business ID |
| `Patient.id` | `patientId` | Business ID |
| `Doctor.specialist` | `specialization` | Renamed for clarity |
| `Doctor.appointment` | `appointmentHours` | Renamed |
| `Doctor.qualification` | `qualification` | Same |
| `Doctor.roomNo` | `roomNo` | Same |
| `Patient.admissionStatus` | `admissionStatus` | Enum |
| `Patient.sex` | `sex` | Enum |
| `Medicine.expiryDate` | `expiryDate` | String (flexible format) |
| `Medicine.quantity` | `quantity` | Same |
| `LabFacility.facility` | `facility` | Same |
| `LabFacility.cost` | `cost` | Same |
| `Facility.name` | `name` | Same |

---

## 11. Open Decisions Requiring Approval

| Decision | Options | Recommendation |
|----------|---------|----------------|
| **Auth Implementation** | None / Basic / JWT / OAuth2 | Start without, add JWT in Phase 2 |
| **Database for Dev** | H2 (in-memory) / MySQL (Docker) / MySQL (local) | MySQL via Docker Compose |
| **Soft Delete** | Hard delete / Soft delete (deleted_at) | Soft delete for audit trail |
| **API Versioning** | URL (/api/v1/) / Header / None | URL versioning from start |
| **Real-time Updates** | Polling / WebSocket / SSE | Polling for dashboard, WebSocket later |
| **File Upload** | Local / S3 / Database | Local for now (medicine images later) |
| **Reporting/Export** | CSV / PDF / Excel | CSV export on list pages |

---

## 12. Risks & Mitigations

| Risk | Impact | Likelihood | Mitigation |
|------|--------|------------|------------|
| Existing business logic loss | High | Medium | Thorough audit, comprehensive tests |
| Data migration issues | High | Low | Flyway migrations, seed scripts |
| Performance with large datasets | Medium | Medium | Pagination, indexing, query optimization |
| UI/UX scope creep | Medium | High | Strict phase gates, design system |
| Browser compatibility | Low | Low | Modern browsers only, polyfills if needed |
| Security vulnerabilities | High | Low | Dependency scanning, security review |

---

## 13. Next Steps

1. ✅ Complete Feature Audit (`FEATURE_AUDIT.md`)
2. ✅ Define Target Architecture (`ARCHITECTURE.md`)
3. ⏳ **Phase 2: Backend Foundation** - Set up Spring Boot project
4. ⏳ **Phase 3: Frontend Foundation** - Set up React + Vite + Tailwind
5. ⏳ **Phase 4: Feature Implementation** - Module by module
6. ⏳ **Phase 5: Integration & Polish** - Connect, test, optimize
7. ⏳ **Phase 6: Documentation & Delivery** - README, API docs