import { useQuery, useMutation, useQueryClient } from '@tanstack/react-query';
import { apiService } from '@/services/api';
import {
  PatientRequest,
  DoctorRequest,
  StaffRequest,
  MedicineRequest,
  FacilityRequest,
  LabFacilityRequest,
  Facility,
} from '@/types';
import { toast } from 'sonner';

// Patients
export function usePatients(params: { page?: number; size?: number; sort?: string; direction?: string; search?: string }) {
  return useQuery({
    queryKey: ['patients', params],
    queryFn: () => {
      if (params.search) {
        return apiService.searchPatients(params.search, params.page ?? 0, params.size ?? 10);
      }
      return apiService.getPatients(params);
    },
  });
}

export function usePatient(id: number) {
  return useQuery({
    queryKey: ['patients', id],
    queryFn: () => apiService.getPatientById(id),
    enabled: !!id,
  });
}

export function useSearchPatients(name: string) {
  return useQuery({
    queryKey: ['patients', 'search', name],
    queryFn: () => apiService.searchPatients(name),
    enabled: !!name && name.length > 2,
  });
}

export function useCreatePatient() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (patient: PatientRequest) => apiService.createPatient(patient),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['patients'] });
      toast.success('Patient created successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useUpdatePatient() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ id, patient }: { id: number; patient: PatientRequest }) =>
      apiService.updatePatient(id, patient),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['patients'] });
      toast.success('Patient updated successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useDeletePatient() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (id: number) => apiService.deletePatient(id),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['patients'] });
      toast.success('Patient deleted successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

// Doctors
export function useDoctors(params: { page?: number; size?: number; sort?: string; direction?: string; search?: string; specialization?: string }) {
  return useQuery({
    queryKey: ['doctors', params],
    queryFn: async () => {
      if (params.search && params.specialization) {
        // Search by name first, then filter by specialization
        const data = await apiService.searchDoctors(params.search, params.page ?? 0, params.size ?? 10);
        const filteredContent = data.content.filter(d => d.specialization === params.specialization);
        return {
          ...data,
          content: filteredContent,
          totalElements: filteredContent.length,
          totalPages: Math.ceil(filteredContent.length / (params.size ?? 10)),
        };
      }
      if (params.search) {
        return apiService.searchDoctors(params.search, params.page ?? 0, params.size ?? 10);
      }
      if (params.specialization) {
        return apiService.filterDoctorsBySpecialization(params.specialization, params.page ?? 0, params.size ?? 10);
      }
      return apiService.getDoctors(params);
    },
  });
}

export function useDoctor(id: number) {
  return useQuery({
    queryKey: ['doctors', id],
    queryFn: () => apiService.getDoctorById(id),
    enabled: !!id,
  });
}

export function useFilterDoctorsBySpecialization(specialization: string) {
  return useQuery({
    queryKey: ['doctors', 'specialization', specialization],
    queryFn: () => apiService.filterDoctorsBySpecialization(specialization),
    enabled: !!specialization,
  });
}

export function useDistinctSpecializations() {
  return useQuery({
    queryKey: ['doctors', 'specializations'],
    queryFn: () => apiService.getDistinctSpecializations(),
  });
}

export function useSearchDoctors(name: string) {
  return useQuery({
    queryKey: ['doctors', 'search', name],
    queryFn: () => apiService.searchDoctors(name),
    enabled: !!name && name.length > 2,
  });
}

export function useCreateDoctor() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (doctor: DoctorRequest) => apiService.createDoctor(doctor),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['doctors'] });
      toast.success('Doctor created successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useUpdateDoctor() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ id, doctor }: { id: number; doctor: DoctorRequest }) =>
      apiService.updateDoctor(id, doctor),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['doctors'] });
      toast.success('Doctor updated successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useDeleteDoctor() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (id: number) => apiService.deleteDoctor(id),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['doctors'] });
      toast.success('Doctor deleted successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

// Staff
export function useStaff(params: { page?: number; size?: number; sort?: string; direction?: string; search?: string; designation?: string; department?: string }) {
  return useQuery({
    queryKey: ['staff', params],
    queryFn: async () => {
      if (params.search) {
        const data = await apiService.searchStaff(params.search, params.page ?? 0, params.size ?? 10);
        let content = data.content;
        if (params.designation) {
          content = content.filter(s => s.designation === params.designation);
        }
        if (params.department) {
          content = content.filter(s => s.department === params.department);
        }
        return {
          ...data,
          content,
          totalElements: content.length,
          totalPages: Math.ceil(content.length / (params.size ?? 10)),
        };
      }

      if (params.designation && params.department) {
        const data = await apiService.filterStaffByDesignation(params.designation, params.page ?? 0, params.size ?? 10);
        const filteredContent = data.content.filter(s => s.department === params.department);
        return {
          ...data,
          content: filteredContent,
          totalElements: filteredContent.length,
          totalPages: Math.ceil(filteredContent.length / (params.size ?? 10)),
        };
      }

      if (params.designation) {
        return apiService.filterStaffByDesignation(params.designation, params.page ?? 0, params.size ?? 10);
      }
      if (params.department) {
        return apiService.filterStaffByDepartment(params.department, params.page ?? 0, params.size ?? 10);
      }
      return apiService.getStaff(params);
    },
  });
}

export function useStaffMember(id: number) {
  return useQuery({
    queryKey: ['staff', id],
    queryFn: () => apiService.getStaffById(id),
    enabled: !!id,
  });
}

export function useSearchStaff(name: string) {
  return useQuery({
    queryKey: ['staff', 'search', name],
    queryFn: () => apiService.searchStaff(name),
    enabled: !!name && name.length > 2,
  });
}

export function useCreateStaff() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (staff: StaffRequest) => apiService.createStaff(staff),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['staff'] });
      toast.success('Staff member created successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useUpdateStaff() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ id, staff }: { id: number; staff: StaffRequest }) =>
      apiService.updateStaff(id, staff),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['staff'] });
      toast.success('Staff member updated successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useDeleteStaff() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (id: number) => apiService.deleteStaff(id),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['staff'] });
      toast.success('Staff member deleted successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useFilterStaffByDesignation(designation: string) {
  return useQuery({
    queryKey: ['staff', 'designation', designation],
    queryFn: () => apiService.filterStaffByDesignation(designation),
    enabled: !!designation,
  });
}

export function useFilterStaffByDepartment(department: string) {
  return useQuery({
    queryKey: ['staff', 'department', department],
    queryFn: () => apiService.filterStaffByDepartment(department),
    enabled: !!department,
  });
}

export function useDistinctDesignations() {
  return useQuery({
    queryKey: ['staff', 'designations'],
    queryFn: () => apiService.getDistinctDesignations(),
  });
}

export function useDistinctDepartments() {
  return useQuery({
    queryKey: ['staff', 'departments'],
    queryFn: () => apiService.getDistinctDepartments(),
  });
}

// Medicines
export function useMedicines(params: { page?: number; size?: number; sort?: string; direction?: string; search?: string }) {
  return useQuery({
    queryKey: ['medicines', params],
    queryFn: () => {
      if (params.search) {
        return apiService.searchMedicines(params.search, params.page ?? 0, params.size ?? 10);
      }
      return apiService.getMedicines(params);
    },
  });
}

export function useMedicine(id: number) {
  return useQuery({
    queryKey: ['medicines', id],
    queryFn: () => apiService.getMedicineById(id),
    enabled: !!id,
  });
}

export function useSearchMedicines(name: string) {
  return useQuery({
    queryKey: ['medicines', 'search', name],
    queryFn: () => apiService.searchMedicines(name),
    enabled: !!name && name.length > 2,
  });
}

export function useLowStockMedicines() {
  return useQuery({
    queryKey: ['medicines', 'low-stock'],
    queryFn: () => apiService.getLowStockMedicines(),
  });
}

export function useExpiringSoonMedicines() {
  return useQuery({
    queryKey: ['medicines', 'expiring-soon'],
    queryFn: () => apiService.getExpiringSoonMedicines(),
  });
}

export function useMedicinesByCategory(category: string, params: { page?: number; size?: number; sort?: string; direction?: string }) {
  return useQuery({
    queryKey: ['medicines', 'category', category, params],
    queryFn: () => apiService.searchMedicinesByCategory(category, params.page ?? 0, params.size ?? 10),
    enabled: !!category && category.length > 0,
  });
}

export function useCreateMedicine() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (medicine: MedicineRequest) => apiService.createMedicine(medicine),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['medicines'] });
      toast.success('Medicine created successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useUpdateMedicine() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ id, medicine }: { id: number; medicine: MedicineRequest }) =>
      apiService.updateMedicine(id, medicine),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['medicines'] });
      toast.success('Medicine updated successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useUpdateMedicineInventory() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ id, quantity }: { id: number; quantity: number }) =>
      apiService.updateMedicineInventory(id, quantity),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['medicines'] });
      toast.success('Inventory updated successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useDeleteMedicine() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (id: number) => apiService.deleteMedicine(id),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['medicines'] });
      toast.success('Medicine deleted successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

// Facilities
export function useFacilities(params: { page?: number; size?: number; sort?: string; direction?: string; search?: string; location?: string }) {
  return useQuery({
    queryKey: ['facilities', params],
    queryFn: async () => {
      if (params.search && params.location) {
        // Search by name first, then filter by location
        const searchResults = await apiService.searchFacilities(params.search, params.page ?? 0, params.size ?? 10);
        // Filter the results on the client side
        const filteredContent = searchResults.content.filter((f: Facility) =>
          f.location && f.location.toLowerCase().includes(params.location!.toLowerCase())
        );
        return {
          ...searchResults,
          content: filteredContent,
          totalElements: filteredContent.length,
          totalPages: Math.ceil(filteredContent.length / (params.size ?? 10)),
        };
      }
      if (params.search) {
        return apiService.searchFacilities(params.search, params.page ?? 0, params.size ?? 10);
      }
      if (params.location) {
        return apiService.filterFacilitiesByLocation(params.location, params.page ?? 0, params.size ?? 10);
      }
      return apiService.getFacilities(params);
    },
  });
}

export function useCreateFacility() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (facility: FacilityRequest) => apiService.createFacility(facility),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['facilities'] });
      toast.success('Facility created successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useUpdateFacility() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ id, facility }: { id: number; facility: FacilityRequest }) =>
      apiService.updateFacility(id, facility),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['facilities'] });
      toast.success('Facility updated successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useDeleteFacility() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (id: number) => apiService.deleteFacility(id),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['facilities'] });
      toast.success('Facility deleted successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useFilterFacilitiesByLocation(location: string) {
  return useQuery({
    queryKey: ['facilities', 'location', location],
    queryFn: () => apiService.filterFacilitiesByLocation(location),
    enabled: !!location,
  });
}

export function useDistinctLocations() {
  return useQuery({
    queryKey: ['facilities', 'locations'],
    queryFn: () => apiService.getDistinctLocations(),
  });
}

// Lab Facilities
export function useLabFacilities(params: { page?: number; size?: number; sort?: string; direction?: string; search?: string }) {
  return useQuery({
    queryKey: ['lab-facilities', params],
    queryFn: () => {
      if (params.search) {
        return apiService.searchLabFacilities(params.search, params.page ?? 0, params.size ?? 10);
      }
      return apiService.getLabFacilities(params);
    },
  });
}

export function useCreateLabFacility() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (labFacility: LabFacilityRequest) => apiService.createLabFacility(labFacility),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['lab-facilities'] });
      toast.success('Lab facility created successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useUpdateLabFacility() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: ({ id, labFacility }: { id: number; labFacility: LabFacilityRequest }) =>
      apiService.updateLabFacility(id, labFacility),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['lab-facilities'] });
      toast.success('Lab facility updated successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

export function useDeleteLabFacility() {
  const queryClient = useQueryClient();
  return useMutation({
    mutationFn: (id: number) => apiService.deleteLabFacility(id),
    onSuccess: () => {
      queryClient.invalidateQueries({ queryKey: ['lab-facilities'] });
      toast.success('Lab facility deleted successfully');
    },
    onError: (error: Error) => {
      toast.error(error.message);
    },
  });
}

// Dashboard
export function useDashboardSummary() {
  return useQuery({
    queryKey: ['dashboard-summary'],
    queryFn: () => apiService.getDashboardSummary(),
    refetchInterval: 30000, // Refresh every 30 seconds
  });
}