# PRD.md — MediCore Hospital Management System

**Document status:** Initial product requirements  
**Project type:** Modernize an existing Java Hospital Management System into a full-stack web application  
**Working product name:** MediCore (renameable)  
**Primary objective:** Deliver a polished, responsive hospital-management website while preserving, completing, and testing the business logic already present in the Java project.

---

## 1. Product vision

Transform the existing Java Hospital Management System into a reliable, easy-to-use web application for managing hospital operations. The application should provide a premium, modern healthcare SaaS experience with a 3D-inspired visual language, while ensuring that every visible feature is backed by real application logic and persistent data.

The existing project screenshots show Java source and compiled class files for:

- `HospitalManagementSystem.java`
- `HospitalManagementSystemCLI.java`
- `Doctor` / `doctor`
- `Patient` / `patient`
- `Staff` / `staff`
- `Facility` / `facility`
- `LabFacility` / `lab`
- `Medicine` / `medical`
- `MyException.java`

A `models` directory and Git repository are also present. These names are discovery clues, not proof of the exact methods or current feature behaviour. Claude Code must inspect the actual source before finalizing implementation scope.

## 2. Product goals

1. Make the system usable through a browser rather than only a command-line interface.
2. Preserve existing working Java business rules and useful domain classes.
3. Provide complete CRUD workflows for supported entities.
4. Persist data in a relational database; do not rely on mock data or browser-only state for core records.
5. Provide search, filtering, validation, clear success/error feedback, and sensible empty/loading states.
6. Make the interface responsive and accessible.
7. Include automated tests and setup documentation so another developer can run the project.

## 3. Non-goals and constraints

- Do not discard or rewrite the existing project before understanding it.
- Do not claim a feature is implemented merely because a dashboard card or button exists.
- Do not invent business rules, medical workflows, billing rules, user roles, or existing capabilities. Record uncertainties and propose safe defaults for approval.
- Do not expose real patient data in demo data, logs, screenshots, or seed files.
- Do not store passwords in plain text.
- Do not commit secrets, database credentials, API keys, or `.env` files.
- Do not delete existing files, Git history, or working functionality without explicit justification and a safe migration plan.
- This is an administrative management tool, not a diagnostic or clinical decision-making system.

## 4. Users and permissions

First inspect whether the existing code defines user accounts or roles. If it does, preserve and map them. If it does not, propose a minimal role model and clearly document it before implementation.

Suggested roles, subject to confirmation:

- **Administrator:** manage users, configuration, and all authorized hospital records.
- **Receptionist:** manage patient registration and appointments.
- **Doctor:** view assigned patients and relevant appointment information.
- **Staff member:** access only the modules and records required for their duties.

Enforce permissions in the backend, not only by hiding frontend navigation items. Unauthorized requests must return appropriate HTTP status codes.

## 5. Functional requirements

### 5.1 Dashboard

Provide an overview with real, database-derived values:

- Total registered patients
- Total doctors
- Total staff
- Available facilities/labs
- Medicine inventory summary, if inventory is supported by the existing domain
- Today's appointments or visits, if appointments exist or are approved as a new module
- Recent activity, if an audit/activity model is implemented

Requirements:
- KPI cards link to their corresponding modules.
- Charts use actual API data and have clear date ranges and labels.
- Include loading, empty, and error states.
- Never display fabricated metrics as live data.

### 5.2 Patient management

Where supported by the existing domain, implement:

- Patient list with pagination, search, sorting, and filters.
- Add patient form.
- Patient details page/drawer.
- Edit patient.
- Delete/archive only if the existing business rules permit it; require confirmation.
- Field validation and duplicate checks where appropriate.
- Clear handling of missing or invalid data.

Inspect the existing `Patient`/`patient` class and preserve its actual fields and validation rules. Do not invent clinical fields without documenting the proposal.

### 5.3 Doctor management

Where supported by the existing domain:

- Doctor directory/list.
- Add, view, edit, and remove/deactivate doctor records as permitted.
- Search by name and filter by available specialties/departments only if those fields exist.
- Show availability only if it is represented by real data and business logic.

Inspect the existing `Doctor`/`doctor` class before designing the forms and API.

### 5.4 Staff management

- List and search staff.
- Add, view, edit, and remove/deactivate staff where permitted.
- Validate required fields.
- Preserve existing staff categories and rules found in source code.

### 5.5 Facilities and laboratory facilities

- Display facilities and lab facilities separately or in a unified directory with clear categories.
- Support create, view, update, and delete only where the existing model and business rules allow it.
- Show availability/capacity only if actual data supports it.
- Inspect `Facility`, `LabFacility`, `facility`, and `lab` classes to identify inheritance or relationships.

### 5.6 Medicine management

- Inspect `Medicine`/`medical` source to determine whether the current feature is a medicine catalogue, stock inventory, or something else.
- Implement only supported operations and fields.
- If inventory quantities and expiry dates exist, provide low-stock/expiry indicators based on real stored values.
- Do not invent dispensing, prescribing, or pharmacy workflows.

### 5.7 Exceptions and validation

Inspect `MyException.java` and all exception handling. Translate domain errors into clear API responses. Use consistent backend validation and user-friendly frontend messages. Do not expose stack traces or internal implementation details to users.

### 5.8 Existing CLI functionality

Create a feature inventory mapping every CLI menu option and operation to:
- Existing source method/class
- Current behaviour
- Proposed web page or API endpoint
- Status: preserved, adapted, missing, or intentionally excluded

Do not remove the CLI until the web equivalent has been tested and the user approves its removal.

## 6. Additional modules: proposal only

The following may be useful, but are not confirmed by the screenshots. Inspect the code and ask for approval before treating them as committed scope:

- Appointment scheduling
- Departments and doctor specialties
- Billing and invoices
- Admission/discharge management
- Prescriptions
- User authentication and role administration
- Audit log and activity history
- Notifications

If a proposed module is not in the current code, label it as a new feature and implement it only after the core existing functionality is understood.

## 7. UX and visual design requirements

### Design direction

Create a premium healthcare SaaS dashboard: clean, trustworthy, modern, and slightly futuristic. Use 3D-inspired depth as an accent, not as a distraction.

### Visual system

- Use a consistent spacing scale, typography system, border radii, shadows, and component states.
- Use a restrained healthcare palette: deep navy/blue, teal or cyan accents, white/light neutral surfaces, and accessible semantic colours.
- Provide a light theme as the default. A dark theme is optional if implemented consistently.
- Use glassmorphism selectively for overlays, navigation, or hero elements; keep tables and forms highly readable.
- Use subtle gradients, layered surfaces, soft shadows, and small 3D hover/tilt effects on selected cards.
- Avoid excessive glow, constant animation, clutter, and low-contrast text.
- Use consistent icons; do not mix unrelated icon styles.
- Use skeleton loaders for meaningful loading states.

### Layout

- Responsive sidebar navigation on desktop, collapsible on tablet, and drawer/bottom navigation pattern on mobile.
- Top bar with page title, breadcrumbs where useful, global search if implemented, notifications only if backed by real data, and profile menu if authentication exists.
- Dashboard overview with KPI cards, charts, and recent records.
- Tables with readable density, pagination, sorting, filters, and row actions.
- Forms with labels, inline validation, helpful hints, and clear save/cancel actions.
- Detail views with logical sections and an obvious edit action.
- Confirmation dialog for destructive actions.
- Toast/snackbar feedback for successful and failed operations.

### Motion

- Use Framer Motion or an equivalent animation library if compatible with the repository.
- Animate page transitions and card entrances subtly.
- Use short hover/press transitions.
- Respect `prefers-reduced-motion`.
- Do not make essential information dependent on animation.

### Accessibility and responsiveness

- Keyboard-accessible navigation and dialogs.
- Visible focus indicators.
- Correct labels and accessible names for inputs and icon buttons.
- Adequate colour contrast.
- Responsive from small mobile screens through desktop.
- Tables must remain usable on mobile through responsive layouts or controlled horizontal scrolling.

## 8. Technical architecture

The architecture below is the recommended target, not an instruction to replace the current stack blindly. First inspect the repository and choose the least disruptive path. If the current Java project is a simple console application, a Spring Boot REST API can be introduced while reusing domain logic.

### Recommended target

**Backend**
- Java and Spring Boot.
- RESTful API with DTOs, validation, service layer, repository layer, and centralized exception handling.
- Spring Data JPA/Hibernate if compatible with the existing model.
- MySQL as the relational database.
- Spring Security if authentication/authorization is in scope.
- OpenAPI/Swagger documentation.

**Frontend**
- React + TypeScript.
- Vite unless the existing repository uses a different suitable build system.
- Tailwind CSS.
- Reusable UI components.
- React Router for navigation.
- TanStack Query or an equivalent for server state.
- React Hook Form + Zod or equivalent for form handling and validation.
- Recharts for data visualization.
- Framer Motion for restrained animation.
- Lucide icons or one consistent icon library.

**Integration**
- Frontend communicates with backend through documented REST endpoints.
- Configure API base URL through environment variables.
- Use a development proxy or configured CORS policy.
- Keep API contracts and DTOs consistent.
- No hardcoded mock data in production workflows.

### Suggested structure

Adapt this to the repository after inspection; do not force a disruptive restructure if an existing layout is already sound.

```text
hospital-management-system/
├── backend/
│   ├── src/main/java/.../
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── entity/
│   │   ├── dto/
│   │   ├── exception/
│   │   └── config/
│   ├── src/main/resources/
│   └── pom.xml
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── layouts/
│   │   ├── pages/
│   │   ├── features/
│   │   ├── services/
│   │   ├── hooks/
│   │   ├── types/
│   │   └── styles/
│   └── package.json
├── docs/
│   ├── FEATURE_AUDIT.md
│   └── API.md
├── PRD.md
└── README.md
```

## 9. Data and API requirements

- Inspect existing fields, constructors, methods, relationships, and validation before designing entities or database tables.
- Use DTOs rather than exposing persistence entities directly.
- Use appropriate HTTP methods and status codes.
- Validate input on the backend even when the frontend also validates.
- Use pagination for potentially large lists.
- Use transactions for multi-step data changes.
- Define safe deletion behaviour and referential integrity.
- Add database migrations (Flyway or Liquibase) if appropriate.
- Seed only clearly labelled synthetic demo data.
- Provide a documented local database setup.
- Avoid returning sensitive information unnecessarily.

Suggested endpoint patterns (final routes must follow the discovered domain and approved scope):

```text
GET    /api/patients
GET    /api/patients/{id}
POST   /api/patients
PUT    /api/patients/{id}
DELETE /api/patients/{id}

GET    /api/doctors
GET    /api/doctors/{id}
POST   /api/doctors
PUT    /api/doctors/{id}
DELETE /api/doctors/{id}

GET    /api/staff
POST   /api/staff
PUT    /api/staff/{id}
DELETE /api/staff/{id}

GET    /api/facilities
POST   /api/facilities
PUT    /api/facilities/{id}
DELETE /api/facilities/{id}

GET    /api/lab-facilities
POST   /api/lab-facilities
PUT    /api/lab-facilities/{id}
DELETE /api/lab-facilities/{id}

GET    /api/medicines
POST   /api/medicines
PUT    /api/medicines/{id}
DELETE /api/medicines/{id}

GET    /api/dashboard/summary
```

These are illustrative contracts. Do not implement endpoints for unsupported entities or operations without checking the source and business rules.

## 10. Non-functional requirements

- Maintainable, modular, readable code.
- No major console errors or unhandled promise rejections.
- Consistent API error format.
- Secure configuration and password handling if authentication is implemented.
- Reasonable performance for ordinary local/small-hospital datasets.
- Responsive and accessible UI.
- Database persistence across restarts.
- Clear logging without sensitive patient information.
- Automated tests for core business logic, APIs, and important frontend flows.

## 11. Testing and acceptance criteria

The project is ready for handoff only when:

1. Existing source files have been inspected and a feature audit is documented.
2. Existing business rules have been preserved or any changes are explicitly documented.
3. The backend starts successfully using documented instructions.
4. The frontend starts successfully using documented instructions.
5. The frontend retrieves real records from the backend.
6. Create, read, update, and permitted delete flows work for each implemented module.
7. Data remains after application/database restart.
8. Search, filters, sorting, and pagination work where displayed.
9. Forms validate invalid and missing values.
10. API failures display helpful feedback.
11. Dashboard metrics come from the backend, not hardcoded values.
12. Navigation, dialogs, buttons, and menus perform their stated actions.
13. Responsive layouts work on mobile, tablet, and desktop.
14. Automated tests pass.
15. No secrets or real patient data are committed.
16. README includes prerequisites, setup, environment variables, database configuration, run commands, test commands, and troubleshooting.

## 12. Delivery phases

### Phase 1 — Discovery and safety
- Inspect all source files and project configuration.
- Identify the current Java version, build system, entry points, and run commands.
- Compile and run the existing application if possible.
- Map CLI options to domain methods.
- Identify duplicate/case-inconsistent classes and determine whether they are separate files or duplicate versions.
- Produce `docs/FEATURE_AUDIT.md`.
- Do not modify or delete files in this phase unless required to make a safe copy or run a non-destructive inspection.

### Phase 2 — Backend foundation
- Set up or adapt the Spring Boot application.
- Reuse/refactor domain logic carefully.
- Add persistence, repositories, services, DTOs, validation, controllers, and exception handling.
- Add API documentation and backend tests.

### Phase 3 — Frontend foundation
- Set up React and TypeScript if approved by repository inspection.
- Create design tokens, layout, sidebar, top bar, reusable components, routing, and responsive behaviour.
- Build dashboard shell and loading/error/empty states.

### Phase 4 — Feature implementation
- Implement the existing confirmed modules one at a time.
- Connect each form, table, chart, and action to real APIs.
- Test each end-to-end workflow before moving to the next.

### Phase 5 — Polish and handoff
- Add motion and 3D-inspired details without compromising usability.
- Test accessibility and responsive layouts.
- Run all tests and production builds.
- Update README, feature audit, and API documentation.

## 13. Open questions to resolve during discovery

- Which Java version and build system does the current project use?
- Are the lowercase and uppercase class names separate source files, or screenshots from different project versions?
- What exact fields and operations exist for each entity?
- Is data currently stored in memory, files, or a database?
- Does authentication already exist?
- Are appointments, billing, admissions, prescriptions, and departments in the current application?
- Should the final deliverable remain in one repository or use separate frontend/backend directories?

## 14. Definition of done

A polished interface alone is not completion. The project is complete when the confirmed existing hospital-management workflows are available through the website, use persistent backend data, are validated and tested, work on mobile and desktop, and can be set up by following the README.
