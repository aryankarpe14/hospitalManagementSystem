# HealthTrack Hospital Management System

A modern full-stack hospital management system built with Spring Boot 3.2.5 (Java 21) backend and React 18 + TypeScript frontend.

## Overview

HealthTrack (formerly MediCore) is a comprehensive hospital management system that provides CRUD operations for patients, doctors, staff, facilities, laboratory facilities, and medicines. The system features a responsive web UI, automated testing, and production-ready deployment configuration.

## Architecture

```mermaid
graph TD
    subgraph Frontend
        F1[React 18 + TypeScript]
        F2[Vite 5.4.21]
        F3[Tailwind CSS]
        F4[React Hook Form + Zod]
        F5[TanStack Table]
        F6[Recharts]
        F7[Framer Motion]
    end

    subgraph Backend
        B1[Spring Boot 3.2.5]
        B2[Java 21]
        B3[Spring Data JPA / Hibernate]
        B4[Flyway DB Migrations]
        B5[H2 In-Memory / MySQL/PostgreSQL]
        B6[Spring MVC + REST Controllers]
    end

    subgraph Integration
        I1[RESTful API over HTTP]
        I2[CORS Configuration]
        I3[JSON Serialization]
    end

    F1 --> I1 --> B6
    B6 --> I1 --> B2
    B2 --> B3 --> B5
    F2 --> I2 --> B6
```

## Quick Start

### Prerequisites

- **Node.js** 18+ (with npm or pnpm)
- **Java JDK** 21
- **Maven** 3.6+
- **Git**

### Running the Project

```bash
# 1. Clone the repository
git clone <repository-url>
cd HealthTrack

# 2. Start the backend
cd backend
mvn spring-boot:run
# Backend runs on http://localhost:8081 (configurable via PORT env var)

# 3. Start the frontend (in a new terminal)
cd frontend
npm install
npm run dev
# Frontend runs on http://localhost:5173

# 4. Open the application
open http://localhost:5173
```

### Building for Production

```bash
# Backend: produces executable jar
cd backend
mvn clean package

# Frontend: produces production build in dist/
cd frontend
npm run build
```

### Running Tests

```bash
# Backend tests (JUnit 5 + MockMvc + Mockito)
cd backend
mvn clean test

# Frontend type checking
cd frontend
npx tsc --noEmit
```

## Backend

### Technology Stack

- **Framework**: Spring Boot 3.2.5
- **Language**: Java 21
- **Persistence**: Spring Data JPA + Hibernate
- **Database**: H2 in-memory (development), MySQL/PostgreSQL (production)
- **Migrations**: Flyway
- **Testing**: JUnit 5, MockMvc, Mockito BDDMockito
- **Build**: Maven

### API Endpoints

| Module | Base Path | Methods |
|--------|-----------|---------|
| Patients | `/api/v1/patients` | GET, POST, GET/{id}, PUT/{id}, DELETE/{id}, GET/search |
| Doctors | `/api/v1/doctors` | GET, POST, GET/{id}, GET/search, GET/specialization, PUT/{id}, DELETE/{id}, GET/specializations |
| Staff | `/api/v1/staff` | GET, GET/{designation,department}, POST, PUT/{id}, DELETE/{id} |
| Medicines | `/api/v1/medicines` | GET, POST, GET/{id}, GET/search, GET/by-category, PUT/{id}, DELETE/{id} |
| Facilities | `/api/v1/facilities` | GET, POST, GET/{id}, GET/search, GET/by-location, PUT/{id}, DELETE/{id} |
| Lab Facilities | `/api/v1/lab-facilities` | GET, POST, GET/{id}, GET/search |
| Dashboard | `/api/v1/dashboard/summary` | GET |

### Key Configuration

- **Application properties**: `backend/src/main/resources/application.yml`
- **CORS Configuration**: `backend/src/main/java/com/medicore/config/CorsConfig.java`
- **Database migration**: `backend/src/main/resources/db/migration/V1__create_tables.sql`, `V2__seed_data.sql`
- **Flyway enabled**: `spring.flyway.enabled: true` (added to fix cold-start schema validation)

### Test Suite

- **53 tests** running across 6 modules
- All `@WebMvcTest` + `@MockBean` tests pass
- Fixed Mockito `InvalidUseOfMatchersException` by wrapping strings in `eq()` matcher
- Fixed StaffController endpoint path mismatch (`/filter/designation` → `/designation`)

### Security

- **Current posture**: No authentication/authorization — all endpoints publicly accessible
- **CORS**: Configured for local development origins (`localhost:5173`, `localhost:3000`, `localhost:8080`)
- **SQL Injection**: Protected via parameterized JPA queries
- **Seed data**: Contains only synthetic, non-real test data (verified safe)

## Frontend

### Technology Stack

- **React 18** with TypeScript
- **Vite 5.4.21** for dev server and build
- **Tailwind CSS** for styling
- **React Hook Form** + **Zod** for form handling and validation
- **TanStack Table** for data tables
- **Recharts** for data visualization
- **Framer Motion** for animations
- **Lucide React** for icons

### Project Structure

```
frontend/
├── src/
│   ├── components/         # Reusable UI components
│   │   ├── Button.tsx
│   │   ├── Input.tsx
│   │   ├── Select.tsx
│   │   ├── Table.tsx
│   │   ├── Card.tsx
│   │   ├── KPICard.tsx
│   │   └── Modal.tsx
│   ├── hooks/
│   │   └── useApi.ts     # Custom API hooks
│   ├── layouts/
│   │   └── MainLayout.tsx # Main layout with sidebar
│   ├── pages/            # Page components
│   │   ├── DashboardPage.tsx
│   │   ├── PatientsPage.tsx
│   │   ├── DoctorsPage.tsx
│   │   ├── StaffPage.tsx
│   │   ├── MedicinesPage.tsx
│   │   ├── FacilitiesPage.tsx
│   │   └── LabFacilitiesPage.tsx
│   ├── services/
│   │   └── api.ts        # API client with fetch wrapper
│   ├── types/
│   │   └── index.ts      # TypeScript type definitions
│   └── styles/
│       └── index.css     # Tailwind imports
├── package.json
└── vite.config.ts
```

### Available Scripts

```bash
npm run dev     # Start development server (port 5173)
npm run build   # Production build (output: dist/)
npm run lint    # ESLint check (4 errors fixed, 19 warnings remain)
npx tsc --noEmit  # TypeScript type checking (0 errors)
```

### API Integration

All frontend API calls route through `src/services/api.ts` with base URL `http://localhost:8081/api/v1` (configurable via `VITE_API_URL` env variable). The Vite development proxy rewrites `/api` requests to `http://localhost:8081/api/v1`.

### Known Type Mismatches (Low Impact)

| Field | Backend Type | Frontend Type | Notes |
|-------|-------------|---------------|-------|
| `Doctor.sex` / `DoctorRequest.sex` | `String` (with `@Enumerated(EnumType.STRING)`) | `'MALE' \| 'FEMALE' \| 'OTHER'` enum | Frontend receives strings; can parse to enum |
| `Medicine.expiryDate` | `String` (no format) | `string` | Ensure ISO 8601 "YYYY-MM-DD" format |
| `MedicineResponse.price` / `StaffResponse.salary` / `DoctorResponse.salary` | `BigDecimal` | `number` | JSON may serialize as string "15.50" |
| `PatientResponse.sex` | `@Enumerated(EnumType.STRING)` → `"MALE"/"FEMALE"` | enum `'MALE' \| 'FEMALE' \| 'OTHER'` | Low impact, frontend can parse |

## Available Modules

### Patients

- List patients with pagination, search, and sorting
- Add new patient records
- View patient details
- Edit patient information
- Delete patients
- Search by name

### Doctors

- List doctors with search and specialization filter
- View doctor profiles
- Add new doctor records
- Edit doctor information
- Delete doctors
- View distinct specializations

### Staff

- List staff with search
- View staff details
- Filter by designation and department
- Add new staff records
- Edit staff information
- Delete staff
- View distinct designations and departments

### Medicines

- List medicines with search and category filter
- View medicine details
- Add new medicine records
- Update medicine inventory (PATCH)
- Delete medicines
- Search by name or category
- Low stock and expiring soon alerts

### Facilities

- List facilities with search and location filter
- View facility details
- Add new facility records
- Edit facility information
- Delete facilities
- View facilities by location

### Lab Facilities

- List lab facilities with search
- View lab facility details
- Add new lab facility records
- Edit lab facility information
- Delete lab facilities
- Search by name

### Dashboard

- Summary statistics KPI cards
- Real-time data from backend API
- Loading and error states
- Responsive layout

## Development Notes

### Backend Development

```bash
# Compile only (no tests)
mvn compile

# Run specific test
mvn test -Dtest=PatientControllerTest

# Generate jar
mvn clean package
```

### Frontend Development

```bash
# Install dependencies
npm install

# Start dev server with hot reload
npm run dev

# Run linting
npm run lint

# Check TypeScript types
npx tsc --noEmit

# Build for production
npm run build
```

### CORS Configuration

The backend CORS configuration (`CorsConfig.java`) allows requests from:

- `http://localhost:5173` (Vite default)
- `http://localhost:3000` (Create React App default)
- `http://localhost:8080` (Backend port)

For production, restrict `allowedOrigins` to the production frontend domain only.

### Database Migration

Flyway migrations are located at `backend/src/main/resources/db/migration/`:

- `V1__create_tables.sql` — Creates all entity tables and seed data
- `V2__seed_data.sql` — Inserts synthetic demo data (no real patient data)

### Security Constraints

- **Do not expose real patient data** in demo data, logs, screenshots, or seed files
- Seed data contains only generic records (PAT001-6, DOC001-6, etc.)
- No authentication implemented in current version (all endpoints publicly accessible)
- For production: add Spring Security with JWT/session-based auth and RBAC

## License

MIT

## References

- `docs/FINAL_PROJECT_VERIFICATION.md` — Comprehensive verification report
- `docs/API_INTEGRATION_REPORT.md` — Frontend-backend connectivity audit
- `docs/SECURITY_AUDIT_REPORT.md` — Security assessment
- `PRD.md` — Product requirements document