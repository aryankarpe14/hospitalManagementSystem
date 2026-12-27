import { useState, useEffect } from 'react';
import { Table } from '@/components';
import { usePatients, useDeletePatient } from '@/hooks/useApi';
import { Trash2, Edit } from 'lucide-react';
import { motion } from 'framer-motion';
import type { Patient } from '@/types';

interface PatientsPageProps {
  onPatientModalOpen: (data?: any) => void;
}

export default function PatientsPage({ onPatientModalOpen }: PatientsPageProps) {
  const [page, setPage] = useState(0);
  const [searchTerm, setSearchTerm] = useState('');
  const [debouncedSearchTerm, setDebouncedSearchTerm] = useState('');

  // Debounce search term
  useEffect(() => {
    const timer = setTimeout(() => {
      setDebouncedSearchTerm(searchTerm);
    }, 300);
    return () => clearTimeout(timer);
  }, [searchTerm]);

  const { data, isLoading, isError } = usePatients({
    page,
    size: 10,
    search: debouncedSearchTerm || undefined,
  });

  const deleteMutation = useDeletePatient();

  const handleDelete = (id: number) => {
    if (window.confirm('Are you sure you want to delete this patient?')) {
      deleteMutation.mutate(id);
    }
  };

  const columns = [
    { key: 'patientId', header: 'Patient ID' },
    { key: 'name', header: 'Name' },
    { key: 'disease', header: 'Disease', hideOnMobile: true },
    {
      key: 'sex',
      header: 'Sex',
      hideOnMobile: true,
      render: (value: string) => {
        const isMale = value === 'MALE';
        return (
          <span
            className="px-2 py-1 text-xs font-medium rounded-full"
            style={{
              backgroundColor: isMale ? '#dbeafe' : '#fce7f3',
              color: isMale ? '#1e40af' : '#be185d',
            }}
          >
            {value}
          </span>
        );
      },
    },
    { key: 'admissionStatus', header: 'Status' },
    { key: 'age', header: 'Age', hideOnMobile: true },
    {
      key: 'actions',
      header: 'Actions',
      render: (_: unknown, row: Patient) => (
        <div className="flex items-center gap-2">
          <button
            onClick={() => onPatientModalOpen(row)}
            className="p-2 text-slate-600 hover:text-primary-600 hover:bg-slate-100 rounded"
            aria-label="Edit"
          >
            <Edit className="w-4 h-4" />
          </button>
          <button
            onClick={() => handleDelete(row.id)}
            disabled={deleteMutation.isPending}
            className="p-2 text-slate-600 hover:text-danger-600 hover:bg-slate-100 rounded"
            aria-label="Delete"
          >
            <Trash2 className="w-4 h-4" />
          </button>
        </div>
      ),
    },
  ];

  return (
    <motion.div
      initial={{ opacity: 0 }}
      animate={{ opacity: 1 }}
      transition={{ duration: 0.2 }}
      className="space-y-6"
    >
      <div className="flex items-center justify-between">
        <h1 className="text-2xl font-bold text-slate-900">Patients</h1>
        <button
          onClick={() => onPatientModalOpen()}
          className="px-4 py-2 bg-primary-600 text-white rounded-xl hover:bg-primary-700 transition-colors"
        >
          Add Patient
        </button>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200">
        <div className="p-4 border-b border-slate-200">
          <input
            type="text"
            placeholder="Search patients..."
            className="w-full md:w-64 px-3 py-2 rounded-xl border border-slate-300 focus:ring-2 focus:ring-primary-500"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>

        <Table
          columns={columns}
          data={data?.content ?? []}
          loading={isLoading}
          emptyMessage="No patients found"
          pagination={{
            page,
            size: data?.size ?? 10,
            totalElements: data?.totalElements ?? 0,
            totalPages: data?.totalPages ?? 0,
            onPageChange: setPage,
          }}
        />
      </div>

      {isError && (
        <div className="text-center py-8 text-danger-600">
          Failed to load patients. Please try again.
        </div>
      )}
    </motion.div>
  );
}