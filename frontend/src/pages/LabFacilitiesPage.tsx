import { useState, useEffect } from 'react';
import { Table } from '@/components';
import { useLabFacilities, useDeleteLabFacility } from '@/hooks/useApi';
import { Trash2, Edit } from 'lucide-react';
import { motion } from 'framer-motion';

interface LabFacilitiesPageProps {
  onLabFacilityModalOpen: (data?: any) => void;
}

export default function LabFacilitiesPage({ onLabFacilityModalOpen }: LabFacilitiesPageProps) {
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

  const { data, isLoading, isError } = useLabFacilities({
    page,
    size: 10,
    search: debouncedSearchTerm || undefined,
  });

  const deleteMutation = useDeleteLabFacility();

  const handleDelete = (id: number) => {
    if (window.confirm('Are you sure you want to delete this lab facility?')) {
      deleteMutation.mutate(id);
    }
  };

  const columns = [
    { key: 'labCode', header: 'Lab Code' },
    { key: 'name', header: 'Name' },
    { key: 'location', header: 'Location' },
    { key: 'testType', header: 'Test Type' },
    {
      key: 'actions',
      header: 'Actions',
      render: (_: any, row: any) => (
        <div className="flex items-center gap-2">
          <button
            onClick={() => onLabFacilityModalOpen(row)}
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
        <h1 className="text-2xl font-bold text-slate-900">Lab Facilities</h1>
        <button
          onClick={() => onLabFacilityModalOpen()}
          className="px-4 py-2 bg-primary-600 text-white rounded-xl hover:bg-primary-700 transition-colors"
        >
          Add Lab Facility
        </button>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200">
        <div className="p-4 border-b border-slate-200">
          <input
            type="text"
            placeholder="Search lab facilities..."
            className="w-full md:w-64 px-3 py-2 rounded-xl border border-slate-300 focus:ring-2 focus:ring-primary-500"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
        </div>

        <Table
          columns={columns}
          data={data?.content ?? []}
          loading={isLoading}
          emptyMessage="No lab facilities found"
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
          Failed to load lab facilities. Please try again.
        </div>
      )}
    </motion.div>
  );
}