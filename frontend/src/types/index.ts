// Entity Types
export interface Patient {
  id: number;
  patientId: string;
  name: string;
  disease: string;
  sex: string;
  admissionStatus: string;
  age: number;
}

export interface Doctor {
  id: number;
  doctorId: string;
  name: string;
  specialization: string;
  sex: string;
  salary: number;
}

export interface Staff {
  id: number;
  staffId: string;
  name: string;
  sex: string;
  salary: number;
  designation: string;
  department: string;
}

export interface Medicine {
  id: number;
  medicineCode: string;
  name: string;
  category: string;
  expiryDate: string;
  price: number;
  quantity: number;
}

export interface Facility {
  id: number;
  facilityCode: string;
  name: string;
  location: string;
  capacity: number;
  availableBeds: number;
}

export interface LabFacility {
  id: number;
  labCode: string;
  name: string;
  location: string;
  testType: string;
  availableTests: string;
  turnAroundTime: string;
}

// Response Types
export interface PageResponse<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  number: number;
  size: number;
  last: boolean;
  first: boolean;
}

export interface DashboardSummaryResponse {
  totalPatients: number;
  totalDoctors: number;
  totalStaff: number;
  totalFacilities: number;
  totalLabFacilities: number;
  totalMedicines: number;
  totalInventoryQuantity: number;
  lowStockCount: number;
}

// Request Types
export interface PatientRequest {
  patientId: string;
  name: string;
  disease?: string;
  sex: string;
  admissionStatus: string;
  age: number;
}

export interface DoctorRequest {
  doctorId: string;
  name: string;
  specialization?: string;
  sex: string;
  salary: number;
}

export interface StaffRequest {
  staffId: string;
  name: string;
  sex: string;
  salary: number;
  designation: string;
  department: string;
}

export interface MedicineRequest {
  medicineCode: string;
  name: string;
  category?: string;
  expiryDate: string;
  price: number;
  quantity: number;
}

export interface FacilityRequest {
  facilityCode: string;
  name: string;
  location: string;
  capacity: number;
  availableBeds: number;
}

export interface LabFacilityRequest {
  labCode: string;
  name: string;
  location?: string;
  testType?: string;
  availableTests?: string;
  turnAroundTime?: string;
}

// UI Types
export interface ModalProps<T> {
  open: boolean;
  onClose: () => void;
  initialData?: T;
}

export interface TableColumn<T> {
  key: keyof T | string;
  header: string;
  sortable?: boolean;
  render?: (value: any, row: T) => React.ReactNode;
}

export type PaginationState = {
  page: number;
  size: number;
  sort: string;
  direction: 'asc' | 'desc';
};