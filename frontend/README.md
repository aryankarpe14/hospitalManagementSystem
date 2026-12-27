# HealthTrack Frontend

A modern React + TypeScript frontend for the Hospital Management System, built with Vite and Tailwind CSS.

## Features

- **Dashboard**: Overview statistics with KPI cards
- **Patients Module**: CRUD operations for patient management
- **Doctors Module**: Doctor profiles and scheduling
- **Staff Module**: Staff management and assignments
- **Medicines Module**: Inventory tracking for hospital medicines
- **Facilities Module**: Hospital facilities management
- **Lab Facilities Module**: Laboratory equipment and services

## Tech Stack

- **React 18** with TypeScript
- **Vite** for build tool and development server
- **Tailwind CSS** for styling
- **Framer Motion** for animations
- **Recharts** for data visualization
- **TanStack Query** for server state management
- **React Hook Form** + **Zod** for form handling
- **Lucide React** for icons

## Getting Started

### Prerequisites

- Node.js 18+ or pnpm
- Backend server running on http://localhost:8081

### Installation

```bash
cd frontend
npm install
# or
pnpm install
```

### Development

```bash
npm run dev
```

The development server will be available at http://localhost:5173

### Building

```bash
npm run build
```

The production build will be in the `dist` folder.

### Linting

```bash
npm run lint
```

## API Integration

The frontend consumes the backend API at `http://localhost:8081/api/v1`. All API responses are typed and paginated.

## Project Structure

```
src/
├── api.config.ts      # API base URL configuration
├── App.tsx           # Main application with routes
├── main.tsx          # Entry point
├── components/       # Reusable UI components
│   ├── Button.tsx
│   ├── Input.tsx
│   ├── Select.tsx
│   ├── Table.tsx
│   ├── Card.tsx
│   ├── KPICard.tsx
│   └── Modal.tsx
├── hooks/
│   └── useApi.ts     # Custom API hooks
├── layouts/
│   └── MainLayout.tsx # Main layout with sidebar
├── pages/            # Page components
│   ├── DashboardPage.tsx
│   ├── PatientsPage.tsx
│   ├── DoctorsPage.tsx
│   ├── StaffPage.tsx
│   ├── MedicinesPage.tsx
│   ├── FacilitiesPage.tsx
│   └── LabFacilitiesPage.tsx
├── services/
│   └── api.ts        # API client
├── types/
│   └── index.ts      # TypeScript type definitions
└── styles/
    └── index.css     # Tailwind imports
```

## Module Descriptions

### Dashboard
- Summary statistics for patients, doctors, staff, and medicines
- Quick navigation to all modules
- Real-time data from backend API

### Patients
- View, add, edit, and delete patient records
- Search and filter patients
- Pagination support

### Doctors
- Manage doctor profiles
- View specializations and details
- Search by name or specialization

### Staff
- Staff management by department and designation
- View staff details and assignments

### Medicines
- Inventory tracking for hospital medicines
- Low stock alerts
- Category-based search

### Facilities & Lab Facilities
- Track available hospital facilities
- Lab equipment and services management
- Location-based filtering

## Responsive Design

The application is fully responsive and works on:
- Desktop (1024px+)
- Tablet (768px - 1023px)
- Mobile (below 768px)

## Animation

3D-inspired animations are implemented using Framer Motion, including:
- Staggered element animations
- Hover effects
- Page transitions
- Modal animations

## License

MIT