import { Routes, Route, Navigate } from 'react-router-dom';
import MainLayout from '@/layouts/MainLayout';
import DashboardPage from '@/pages/DashboardPage';
import PatientsPage from '@/pages/PatientsPage';
import DoctorsPage from '@/pages/DoctorsPage';
import StaffPage from '@/pages/StaffPage';
import MedicinesPage from '@/pages/MedicinesPage';
import FacilitiesPage from '@/pages/FacilitiesPage';
import LabFacilitiesPage from '@/pages/LabFacilitiesPage';
import PatientFormModal from '@/components/PatientFormModal';
import DoctorFormModal from '@/components/DoctorFormModal';
import StaffFormModal from '@/components/StaffFormModal';
import MedicineFormModal from '@/components/MedicineFormModal';
import FacilityFormModal from '@/components/FacilityFormModal';
import LabFacilityFormModal from '@/components/LabFacilityFormModal';
import { useState } from 'react';
import type { Patient, Doctor, Staff, Medicine, Facility, LabFacility } from '@/types';

function App() {
  const [patientModal, setPatientModal] = useState<{ open: boolean; data?: Patient }>({ open: false });
  const [doctorModal, setDoctorModal] = useState<{ open: boolean; data?: Doctor }>({ open: false });
  const [staffModal, setStaffModal] = useState<{ open: boolean; data?: Staff }>({ open: false });
  const [medicineModal, setMedicineModal] = useState<{ open: boolean; data?: Medicine }>({ open: false });
  const [facilityModal, setFacilityModal] = useState<{ open: boolean; data?: Facility }>({ open: false });
  const [labFacilityModal, setLabFacilityModal] = useState<{ open: boolean; data?: LabFacility }>({ open: false });

  return (
    <MainLayout>
      <Routes>
        <Route path="/" element={<Navigate to="/dashboard" replace />} />
        <Route path="/dashboard" element={<DashboardPage />} />
        <Route path="/patients" element={<PatientsPage onPatientModalOpen={(data) => setPatientModal({ open: true, data })} />} />
        <Route path="/doctors" element={<DoctorsPage onDoctorModalOpen={(data) => setDoctorModal({ open: true, data })} />} />
        <Route path="/staff" element={<StaffPage onStaffModalOpen={(data) => setStaffModal({ open: true, data })} />} />
        <Route path="/medicines" element={<MedicinesPage onMedicineModalOpen={(data) => setMedicineModal({ open: true, data })} />} />
        <Route path="/facilities" element={<FacilitiesPage onFacilityModalOpen={(data) => setFacilityModal({ open: true, data })} />} />
        <Route path="/lab-facilities" element={<LabFacilitiesPage onLabFacilityModalOpen={(data) => setLabFacilityModal({ open: true, data })} />} />
      </Routes>

      {/* Modals */}
      <PatientFormModal
        open={patientModal.open}
        onClose={() => setPatientModal({ open: false })}
        initialData={patientModal.data}
      />
      <DoctorFormModal
        open={doctorModal.open}
        onClose={() => setDoctorModal({ open: false })}
        initialData={doctorModal.data}
      />
      <StaffFormModal
        open={staffModal.open}
        onClose={() => setStaffModal({ open: false })}
        initialData={staffModal.data}
      />
      <MedicineFormModal
        open={medicineModal.open}
        onClose={() => setMedicineModal({ open: false })}
        initialData={medicineModal.data}
      />
      <FacilityFormModal
        open={facilityModal.open}
        onClose={() => setFacilityModal({ open: false })}
        initialData={facilityModal.data}
      />
      <LabFacilityFormModal
        open={labFacilityModal.open}
        onClose={() => setLabFacilityModal({ open: false })}
        initialData={labFacilityModal.data}
      />
    </MainLayout>
  );
}

export default App;