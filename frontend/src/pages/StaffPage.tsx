import { useState, useEffect } from 'react';
import { Table } from '@/components';
import { useStaff, useDeleteStaff, useDistinctDesignations, useDistinctDepartments } from '@/hooks/useApi';
import { Trash2, Edit } from 'lucide-react';
import { motion } from 'framer-motion';

interface StaffPageProps {
  onStaffModalOpen: (data?: any) => void;
}

export default function StaffPage({ onStaffModalOpen }: StaffPageProps) {
  const [page, setPage] = useState(0);
  const [searchTerm, setSearchTerm] = useState('');
  const [debouncedSearchTerm, setDebouncedSearchTerm] = useState('');
  const [selectedDesignation, setSelectedDesignation] = useState('');
  const [selectedDepartment, setSelectedDepartment] = useState('');

  // Debounce search term
  useEffect(() => {
    const timer = setTimeout(() => {
      setDebouncedSearchTerm(searchTerm);
    }, 300);
    return () => clearTimeout(timer);
  }, [searchTerm]);

  const { data, isLoading, isError } = useStaff({
    page,
    size: 10,
    search: debouncedSearchTerm || undefined,
    designation: selectedDesignation || undefined,
    department: selectedDepartment || undefined,
  });

  const { data: designationsData, isLoading: isLoadingDesignations } = useDistinctDesignations();
  const { data: departmentsData, isLoading: isLoadingDepartments } = useDistinctDepartments();

  const deleteMutation = useDeleteStaff();

  const handleDelete = (id: number) => {
    if (window.confirm('Are you sure you want to delete this staff member?')) {
      deleteMutation.mutate(id);
    }
  };

  const columns = [
    { key: 'staffId', header: 'Staff ID' },
    { key: 'name', header: 'Name' },
    { key: 'designation', header: 'Designation' },
    { key: 'department', header: 'Department', hideOnMobile: true },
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
            onClick={() => onStaffModalOpen(row)}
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
        <h1 className="text-2xl font-bold text-slate-900">Staff</h1>
        <button
          onClick={() => onStaffModalOpen()}
          className="px-4 py-2 bg-primary-600 text-white rounded-xl hover:bg-primary-700 transition-colors"
        >
          Add Staff
        </button>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200">
        <div className="p-4 border-b border-slate-200 flex flex-col sm:flex-row gap-3">
          <input
            type="text"
            placeholder="Search staff..."
            className="flex-1 px-3 py-2 rounded-xl border border-slate-300 focus:ring-2 focus:ring-primary-500 md:w-64"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
          <select
            value={selectedDesignation}
            onChange={(e) => setSelectedDesignation(e.target.value)}
            className="px-3 py-2 rounded-xl border border-slate-300 bg-white focus:ring-2 focus:ring-primary-500"
            disabled={isLoadingDesignations}
          >
            <option value="">All Designations</option>
            {designationsData?.map((designation) => (
              <option key={designation} value={designation}>{designation}</option>
            ))}
          </select>
          <select
            value={selectedDepartment}
            onChange={(e) => setSelectedDepartment(e.target.value)}
            className="px-3 py-2 rounded-xl border border-slate-300 bg-white focus:ring-2 focus:ring-primary-500"
            disabled={isLoadingDepartments}
          >
            <option value="">All Departments</option>
            {departmentsData?.map((department) => (
              <option key={department} value={department}>{department}</option>
            ))}
          </select>
        </div>

        <Table
          columns={columns}
          data={data?.content ?? []}
          loading={isLoading}
          emptyMessage="No staff found"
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
          Failed to load staff. Please try again.
        </div>
      )}
    </motion.div>
  );
}