import { useState, useEffect } from 'react';
import { Table } from '@/components';
import { useDoctors, useDeleteDoctor, useDistinctSpecializations } from '@/hooks/useApi';
import { Trash2, Edit } from 'lucide-react';
import { motion } from 'framer-motion';

interface DoctorsPageProps {
  onDoctorModalOpen: (data?: any) => void;
}

export default function DoctorsPage({ onDoctorModalOpen }: DoctorsPageProps) {
  const [page, setPage] = useState(0);
  const [searchTerm, setSearchTerm] = useState('');
  const [debouncedSearchTerm, setDebouncedSearchTerm] = useState('');
  const [selectedSpecialization, setSelectedSpecialization] = useState('');

  // Debounce search term
  useEffect(() => {
    const timer = setTimeout(() => {
      setDebouncedSearchTerm(searchTerm);
    }, 300);
    return () => clearTimeout(timer);
  }, [searchTerm]);

  const { data, isLoading, isError } = useDoctors({
    page,
    size: 10,
    search: debouncedSearchTerm || undefined,
    specialization: selectedSpecialization || undefined,
  });

  const { data: specializationsData, isLoading: isLoadingSpecializations } = useDistinctSpecializations();

  const deleteMutation = useDeleteDoctor();

  const handleDelete = (id: number) => {
    if (window.confirm('Are you sure you want to delete this doctor?')) {
      deleteMutation.mutate(id);
    }
  };

  const columns = [
    { key: 'doctorId', header: 'Doctor ID' },
    { key: 'name', header: 'Name' },
    { key: 'specialization', header: 'Specialization' },
    { key: 'sex', header: 'Sex', hideOnMobile: true },
    {
      key: 'salary',
      header: 'Salary',
      render: (value: number) => `$${value.toFixed(2)}`,
    },
    {
      key: 'actions',
      header: 'Actions',
      render: (_: any, row: any) => (
        <div className="flex items-center gap-2">
          <button
            onClick={() => onDoctorModalOpen(row)}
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
        <h1 className="text-2xl font-bold text-slate-900">Doctors</h1>
        <button
          onClick={() => onDoctorModalOpen()}
          className="px-4 py-2 bg-primary-600 text-white rounded-xl hover:bg-primary-700 transition-colors"
        >
          Add Doctor
        </button>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200">
        <div className="p-4 border-b border-slate-200 flex flex-col sm:flex-row gap-3">
          <input
            type="text"
            placeholder="Search doctors..."
            className="flex-1 px-3 py-2 rounded-xl border border-slate-300 focus:ring-2 focus:ring-primary-500 md:w-64"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
          <select
            value={selectedSpecialization}
            onChange={(e) => setSelectedSpecialization(e.target.value)}
            className="px-3 py-2 rounded-xl border border-slate-300 bg-white focus:ring-2 focus:ring-primary-500"
            disabled={isLoadingSpecializations}
          >
            <option value="">All Specializations</option>
            {specializationsData?.map((spec) => (
              <option key={spec} value={spec}>{spec}</option>
            ))}
          </select>
        </div>

        <Table
          columns={columns}
          data={data?.content ?? []}
          loading={isLoading}
          emptyMessage="No doctors found"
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
          Failed to load doctors. Please try again.
        </div>
      )}
    </motion.div>
  );
}