## Frontend-Backend Integration Audit - Mismatches Found

### Critical Issues (Will Cause Compile/Runtime Errors):

1. **Doctor.sex Type Mismatch**
   - Backend: `DoctorRequest.sex` is `String` (plain string, not enum)
   - Frontend: `Doctor.sex` is `'MALE' | 'FEMALE' | 'OTHER'` (TypeScript enum)
   - Frontend: `DoctorRequest.sex` is `'MALE' | 'FEMALE' | 'OTHER'` (TypeScript enum)
   - **Impact**: Type error when assigning String to enum field; runtime may accept but data inconsistency
   - **Fix**: Change `DoctorRequest.sex` in TypeScript to `string` to match backend, OR change backend Doctor entity to use @Enumerated(EnumType.STRING) with Sex enum

2. **Medicine.expiryDate Format**
   - Backend: `MedicineRequest.expiryDate` is `String` (no format specified)
   - Frontend: `Medicine.expiryDate` is `string` 
   - **Impact**: May need specific date format (ISO 8601: "YYYY-MM-DD")
   - **Fix**: Ensure both use ISO date format "YYYY-MM-DD"

3. **LabFacility.turnAroundTime**
   - Backend: `LabFacilityRequest.turnAroundTime` is `String`
   - Frontend: `LabFacility.turnAroundTime` is `string`
   - **Impact**: None detected, but verify SQL type and format

### Field Name Mismatches:

4. **Patient.age vs Age**
   - Backend: `PatientRequest.age` is `Integer` with validation @Min/@Max
   - Frontend: `Patient.age` is `number` in entity type
   - Frontend: `PatientRequest.age` is `number` in request type
   - **Impact**: None, types compatible (Integer vs number)

5. **Staff.department in Request**
   - Backend: `StaffRequest.department` is `String`
   - Frontend: `StaffRequest.department` is `string`
   - **Impact**: None

6. **Facility.availableBeds**
   - Backend: `FacilityRequest.availableBeds` is `Integer`
   - Frontend: `Facility.availableBeds` is `number`
   - **Impact**: None

### DTO Response Field Mappings (Backend → Frontend):

7. **PatientResponse.sex is `@Enumerated(EnumType.STRING)`**
   - Backend serializes as String (e.g., "MALE", "FEMALE")
   - Frontend `Patient.sex` is enum `'MALE' | 'FEMALE' | 'OTHER'`
   - **Impact**: Frontend receives string "MALE" but tries to match against enum values - works at runtime but TypeScript strict mode may flag
   - **Fix**: Either cast or ensure enum values match string representations

8. **MedicineResponse.price is `BigDecimal`**
   - Backend: `MedicineResponse.price` is `BigDecimal` with getter returning BigDecimal
   - Frontend: `Medicine.price` is `number`
   - **Impact**: JSON serialization of BigDecimal may produce string like "15.50" instead of number 15.50
   - **Fix**: Ensure mapper converts BigDecimal to Double or frontend parses string to number

9. **StaffResponse.salary is `BigDecimal`**
   - Backend: `StaffResponse.salary` is `BigDecimal`
   - Frontend: `Staff.salary` is `number`
   - **Impact**: Same as medicine price - JSON may serialize as string
   - **Fix**: MapStruct mapper should convert BigDecimal → Double

10. **DoctorResponse.salary is `BigDecimal`**
    - Backend: `DoctorResponse.salary` is `BigDecimal`
    - Frontend: `Doctor.salary` is `number`
    - **Impact**: Same issue
    - **Fix**: MapStruct mapper conversion

### API Endpoint URL Matching (✓ All Match):

| Frontend API | Backend Controller | Status |
|---|---|---|
| `/api/v1/patients` | `PatientController @RequestMapping("/api/v1/patients")` | ✓ |
| `/api/v1/doctors` | `DoctorController @RequestMapping("/api/v1/doctors")` | ✓ |
| `/api/v1/staff` | `StaffController @RequestMapping("/api/v1/staff")` | ✓ |
| `/api/v1/medicines` | `MedicineController @RequestMapping("/api/v1/medicines")` | ✓ |
| `/api/v1/facilities` | `FacilityController @RequestMapping("/api/v1/facilities")` | ✓ |
| `/api/v1/lab-facilities` | `LabFacilityController @RequestMapping("/api/v1/lab-facilities")` | ✓ |
| `/api/v1/patients/search` | `PatientController GET/search` | ✓ |
| `/api/v1/doctors/search` | `DoctorController GET/search` | ✓ |
| `/api/v1/medicines/search` | `MedicineController GET/search` | ✓ |
| `/api/v1/facilities/search` | `FacilityController GET/search` | ✓ |
| `/api/v1/patients/{id}` | `PatientController GET/{id}` | ✓ |
| `/api/v1/doctors/{id}` | `DoctorController GET/{id}` | ✓ |
| `/api/v1/staff/{id}` | `StaffController GET/{id}` | ✓ |
| `/api/v1/medicines/{id}` | `MedicineController GET/{id}` | ✓ |
| `/api/v1/facilities/{id}` | `FacilityController GET/{id}` | ✓ |
| `/api/v1/lab-facilities/{id}` | `LabFacilityController GET/{id}` | ✓ |

### HTTP Method Verification (✓ All Correct):

| Endpoint | Expected Method | Backend Annotation | Status |
|---|---|---|---|
| Create | POST | `@PostMapping` | ✓ |
| Get by ID | GET | `@GetMapping("/{id}")` | ✓ |
| Get all/paginated | GET | `@GetMapping` | ✓ |
| Search | GET | `@GetMapping("/search")` | ✓ |
| Filter by specialization | GET | `@GetMapping("/specialization")` | ✓ |
| Filter by designation | GET | `@GetMapping("/designation")` | ✓ |
| Filter by department | GET | `@GetMapping("/department")` | ✓ |
| Filter by location | GET | `@GetMapping("/location")` | ✓ |
| Filter by category | GET | `@GetMapping("/category")` | ✓ |
| Filter by name | GET | `@GetMapping("/search?name=")` | ✓ |
| Filter low-stock | GET | `@GetMapping("/low-stock")` | ✓ |
| Filter expiring-soon | GET | `@GetMapping("/expiring-soon")` | ✓ |
| Update | PUT | `@PutMapping("/{id}")` | ✓ |
| Update inventory | PATCH | `@PatchMapping("/{id}/inventory")` | ✓ |
| Delete | DELETE | `@DeleteMapping("/{id}")` | ✓ |

### Validation Issues:

11. **Patient required fields**: `@NotBlank` on patientId and name in backend
    - Frontend must send these fields or backend returns 400
    - Frontend `PatientRequest` has all required fields marked correctly ✓

12. **Doctor required fields**: `@NotBlank` on doctorId and name in backend
    - Frontend `DoctorRequest` has sex as enum but backend expects String
    - **Fix needed**: Change TypeScript `DoctorRequest.sex` from enum to string

13. **Medicine validation**: `@NotBlank` on medicineCode and name in backend
    - Frontend `MedicineRequest` has all required fields ✓

14. **Staff validation**: `@NotNull` on staffId and designation in backend
    - Frontend `StaffRequest` has all required fields ✓

15. **Facility validation**: `@NotBlank` on facilityCode and name in backend
    - Frontend `FacilityRequest` has all required fields ✓

16. **LabFacility validation**: @NotNull on labCode in backend
    - Frontend `LabFacilityRequest` has labCode required ✓

### Summary of Fixes Required:

| # | File | Change |
|---|---|---|
| 1 | `frontend/src/types/index.ts` | Change `DoctorRequest.sex` from `'MALE' | 'FEMALE' | 'OTHER'` to `string` |
| 2 | `frontend/src/types/index.ts` | Consider changing `Doctor.sex` from enum to `string` to match backend |
| 3 | MapStruct mappers | Ensure `BigDecimal` → `number` conversion for: Medicine.price, Doctor.salary, Staff.salary |
| 4 | Frontend API calls | Ensure dates use ISO format "YYYY-MM-DD" for Medicine.expiryDate |
| 5 | All modules | Verify CORS allows frontend origins (already fixed in CorsConfig.java) |

### Already Working Correctly:

- ✅ CORS configuration fixed (WebMvcConfigurer, allowedMethods varargs)
- ✅ All API endpoint URLs match between frontend and backend
- ✅ All HTTP methods match controller annotations
- ✅ All required fields present in request DTOs
- ✅ PageResponse pagination wrapper consistent
- ✅ DashboardSummaryResponse 8 statistics fields aligned
- ✅ Zod validation on frontend complementing Bean Validation on backend
- ✅ MapStruct for entity-to-DTO mapping framework in place

**Priority Fixes:**
1. Fix Doctor.sex type mismatch (critical - will cause TypeScript compilation errors)
2. Ensure BigDecimal → number conversion in mappers (important - affects display values)
3. Verify date format for Medicine.expiryDate (important - date display/parsing)