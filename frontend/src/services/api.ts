import {
  Patient,
  Doctor,
  Staff,
  Medicine,
  Facility,
  LabFacility,
  PageResponse,
  DashboardSummaryResponse,
  PatientRequest,
  DoctorRequest,
  StaffRequest,
  MedicineRequest,
  FacilityRequest,
  LabFacilityRequest,
} from '@/types';

const API_BASE_URL = import.meta.env.VITE_API_URL || '/api/v1';

class ApiService {
  private async request<T>(endpoint: string, options: RequestInit = {}): Promise<T> {
    const url = `${API_BASE_URL}${endpoint}`;
    const config: RequestInit = {
      headers: {
        'Content-Type': 'application/json',
        ...options.headers,
      },
      ...options,
    };

    const response = await fetch(url, config);

    if (!response.ok) {
      const error = await response.json().catch(() => ({ message: 'An error occurred' }));
      throw new Error(error.message || `HTTP error! status: ${response.status}`);
    }

    return response.json();
  }

  // Patients
  async getPatients(params: { page?: number; size?: number; sort?: string; direction?: string }): Promise<PageResponse<Patient>> {
    const queryParams = new URLSearchParams({
      page: (params.page ?? 0).toString(),
      size: (params.size ?? 10).toString(),
      sort: params.sort ?? 'id',
      direction: params.direction ?? 'asc',
    });
    return this.request<PageResponse<Patient>>(`/patients?${queryParams}`);
  }

  async getPatientById(id: number): Promise<Patient> {
    return this.request<Patient>(`/patients/${id}`);
  }

  async searchPatients(name: string, page = 0, size = 10): Promise<PageResponse<Patient>> {
    return this.request<PageResponse<Patient>>(`/patients/search?name=${encodeURIComponent(name)}&page=${page}&size=${size}`);
  }

  async createPatient(patient: PatientRequest): Promise<Patient> {
    return this.request<Patient>('/patients', { method: 'POST', body: JSON.stringify(patient) });
  }

  async updatePatient(id: number, patient: PatientRequest): Promise<Patient> {
    return this.request<Patient>(`/patients/${id}`, { method: 'PUT', body: JSON.stringify(patient) });
  }

  async deletePatient(id: number): Promise<void> {
    await this.request<void>(`/patients/${id}`, { method: 'DELETE' });
  }

  // Doctors
  async getDoctors(params: { page?: number; size?: number; sort?: string; direction?: string }): Promise<PageResponse<Doctor>> {
    const queryParams = new URLSearchParams({
      page: (params.page ?? 0).toString(),
      size: (params.size ?? 10).toString(),
      sort: params.sort ?? 'id',
      direction: params.direction ?? 'asc',
    });
    return this.request<PageResponse<Doctor>>(`/doctors?${queryParams}`);
  }

  async getDoctorById(id: number): Promise<Doctor> {
    return this.request<Doctor>(`/doctors/${id}`);
  }

  async searchDoctors(name: string, page = 0, size = 10): Promise<PageResponse<Doctor>> {
    return this.request<PageResponse<Doctor>>(`/doctors/search?name=${encodeURIComponent(name)}&page=${page}&size=${size}`);
  }

  async filterDoctorsBySpecialization(specialization: string, page = 0, size = 10): Promise<PageResponse<Doctor>> {
    return this.request<PageResponse<Doctor>>(`/doctors/specialization?specialization=${encodeURIComponent(specialization)}&page=${page}&size=${size}`);
  }

  async getDistinctSpecializations(): Promise<string[]> {
    return this.request<string[]>(`/doctors/specializations`);
  }

  async createDoctor(doctor: DoctorRequest): Promise<Doctor> {
    return this.request<Doctor>('/doctors', { method: 'POST', body: JSON.stringify(doctor) });
  }

  async updateDoctor(id: number, doctor: DoctorRequest): Promise<Doctor> {
    return this.request<Doctor>(`/doctors/${id}`, { method: 'PUT', body: JSON.stringify(doctor) });
  }

  async deleteDoctor(id: number): Promise<void> {
    await this.request<void>(`/doctors/${id}`, { method: 'DELETE' });
  }

  // Staff
  async getStaff(params: { page?: number; size?: number; sort?: string; direction?: string }): Promise<PageResponse<Staff>> {
    const queryParams = new URLSearchParams({
      page: (params.page ?? 0).toString(),
      size: (params.size ?? 10).toString(),
      sort: params.sort ?? 'id',
      direction: params.direction ?? 'asc',
    });
    return this.request<PageResponse<Staff>>(`/staff?${queryParams}`);
  }

  async getStaffById(id: number): Promise<Staff> {
    return this.request<Staff>(`/staff/${id}`);
  }

  async searchStaff(name: string, page = 0, size = 10): Promise<PageResponse<Staff>> {
    return this.request<PageResponse<Staff>>(`/staff/search?name=${encodeURIComponent(name)}&page=${page}&size=${size}`);
  }

  async filterStaffByDesignation(designation: string, page = 0, size = 10): Promise<PageResponse<Staff>> {
    return this.request<PageResponse<Staff>>(`/staff/designation?designation=${encodeURIComponent(designation)}&page=${page}&size=${size}`);
  }

  async filterStaffByDepartment(department: string, page = 0, size = 10): Promise<PageResponse<Staff>> {
    return this.request<PageResponse<Staff>>(`/staff/department?department=${encodeURIComponent(department)}&page=${page}&size=${size}`);
  }

  async getDistinctDesignations(): Promise<string[]> {
    return this.request<string[]>(`/staff/designations`);
  }

  async getDistinctDepartments(): Promise<string[]> {
    return this.request<string[]>(`/staff/departments`);
  }

  async createStaff(staff: StaffRequest): Promise<Staff> {
    return this.request<Staff>('/staff', { method: 'POST', body: JSON.stringify(staff) });
  }

  async updateStaff(id: number, staff: StaffRequest): Promise<Staff> {
    return this.request<Staff>(`/staff/${id}`, { method: 'PUT', body: JSON.stringify(staff) });
  }

  async deleteStaff(id: number): Promise<void> {
    await this.request<void>(`/staff/${id}`, { method: 'DELETE' });
  }

  // Medicines
  async getMedicines(params: { page?: number; size?: number; sort?: string; direction?: string }): Promise<PageResponse<Medicine>> {
    const queryParams = new URLSearchParams({
      page: (params.page ?? 0).toString(),
      size: (params.size ?? 10).toString(),
      sort: params.sort ?? 'id',
      direction: params.direction ?? 'asc',
    });
    return this.request<PageResponse<Medicine>>(`/medicines?${queryParams}`);
  }

  async getMedicineById(id: number): Promise<Medicine> {
    return this.request<Medicine>(`/medicines/${id}`);
  }

  async searchMedicines(name: string, page = 0, size = 10): Promise<PageResponse<Medicine>> {
    return this.request<PageResponse<Medicine>>(`/medicines/search?name=${encodeURIComponent(name)}&page=${page}&size=${size}`);
  }

  async searchMedicinesByCategory(category: string, page = 0, size = 10): Promise<PageResponse<Medicine>> {
    return this.request<PageResponse<Medicine>>(`/medicines/category?category=${encodeURIComponent(category)}&page=${page}&size=${size}`);
  }

  async getLowStockMedicines(page = 0, size = 10): Promise<PageResponse<Medicine>> {
    return this.request<PageResponse<Medicine>>(`/medicines/low-stock?page=${page}&size=${size}`);
  }

  async getExpiringSoonMedicines(page = 0, size = 10): Promise<PageResponse<Medicine>> {
    return this.request<PageResponse<Medicine>>(`/medicines/expiring-soon?page=${page}&size=${size}`);
  }

  async createMedicine(medicine: MedicineRequest): Promise<Medicine> {
    return this.request<Medicine>('/medicines', { method: 'POST', body: JSON.stringify(medicine) });
  }

  async updateMedicine(id: number, medicine: MedicineRequest): Promise<Medicine> {
    return this.request<Medicine>(`/medicines/${id}`, { method: 'PUT', body: JSON.stringify(medicine) });
  }

  async updateMedicineInventory(id: number, quantity: number): Promise<Medicine> {
    return this.request<Medicine>(`/medicines/${id}/inventory?quantity=${quantity}`, { method: 'PATCH' });
  }

  async deleteMedicine(id: number): Promise<void> {
    await this.request<void>(`/medicines/${id}`, { method: 'DELETE' });
  }

  // Facilities
  async getFacilities(params: { page?: number; size?: number; sort?: string; direction?: string }): Promise<PageResponse<Facility>> {
    const queryParams = new URLSearchParams({
      page: (params.page ?? 0).toString(),
      size: (params.size ?? 10).toString(),
      sort: params.sort ?? 'id',
      direction: params.direction ?? 'asc',
    });
    return this.request<PageResponse<Facility>>(`/facilities?${queryParams}`);
  }

  async getFacilityById(id: number): Promise<Facility> {
    return this.request<Facility>(`/facilities/${id}`);
  }

  async searchFacilities(name: string, page = 0, size = 10): Promise<PageResponse<Facility>> {
    return this.request<PageResponse<Facility>>(`/facilities/search?name=${encodeURIComponent(name)}&page=${page}&size=${size}`);
  }

  async filterFacilitiesByLocation(location: string, page = 0, size = 10): Promise<PageResponse<Facility>> {
    return this.request<PageResponse<Facility>>(`/facilities/location?location=${encodeURIComponent(location)}&page=${page}&size=${size}`);
  }

  async getDistinctLocations(): Promise<string[]> {
    return this.request<string[]>(`/facilities/locations`);
  }

  async createFacility(facility: FacilityRequest): Promise<Facility> {
    return this.request<Facility>('/facilities', { method: 'POST', body: JSON.stringify(facility) });
  }

  async updateFacility(id: number, facility: FacilityRequest): Promise<Facility> {
    return this.request<Facility>(`/facilities/${id}`, { method: 'PUT', body: JSON.stringify(facility) });
  }

  async deleteFacility(id: number): Promise<void> {
    await this.request<void>(`/facilities/${id}`, { method: 'DELETE' });
  }

  // Lab Facilities
  async getLabFacilities(params: { page?: number; size?: number; sort?: string; direction?: string }): Promise<PageResponse<LabFacility>> {
    const queryParams = new URLSearchParams({
      page: (params.page ?? 0).toString(),
      size: (params.size ?? 10).toString(),
      sort: params.sort ?? 'id',
      direction: params.direction ?? 'asc',
    });
    return this.request<PageResponse<LabFacility>>(`/lab-facilities?${queryParams}`);
  }

  async getLabFacilityById(id: number): Promise<LabFacility> {
    return this.request<LabFacility>(`/lab-facilities/${id}`);
  }

  async searchLabFacilities(name: string, page = 0, size = 10): Promise<PageResponse<LabFacility>> {
    return this.request<PageResponse<LabFacility>>(`/lab-facilities/search?name=${encodeURIComponent(name)}&page=${page}&size=${size}`);
  }

  async createLabFacility(labFacility: LabFacilityRequest): Promise<LabFacility> {
    return this.request<LabFacility>('/lab-facilities', { method: 'POST', body: JSON.stringify(labFacility) });
  }

  async updateLabFacility(id: number, labFacility: LabFacilityRequest): Promise<LabFacility> {
    return this.request<LabFacility>(`/lab-facilities/${id}`, { method: 'PUT', body: JSON.stringify(labFacility) });
  }

  async deleteLabFacility(id: number): Promise<void> {
    await this.request<void>(`/lab-facilities/${id}`, { method: 'DELETE' });
  }

  // Dashboard
  async getDashboardSummary(): Promise<DashboardSummaryResponse> {
    return this.request<DashboardSummaryResponse>('/dashboard/summary');
  }
}

export const apiService = new ApiService();
export default apiService;