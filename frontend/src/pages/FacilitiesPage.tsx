import { useState, useEffect } from 'react';
import { Table } from '@/components';
import { useFacilities, useDeleteFacility, useDistinctLocations } from '@/hooks/useApi';
import { Trash2, Edit } from 'lucide-react';
import { motion } from 'framer-motion';

interface FacilitiesPageProps {
  onFacilityModalOpen: (data?: any) => void;
}

export default function FacilitiesPage({ onFacilityModalOpen }: FacilitiesPageProps) {
  const [page, setPage] = useState(0);
  const [searchTerm, setSearchTerm] = useState('');
  const [debouncedSearchTerm, setDebouncedSearchTerm] = useState('');
  const [selectedLocation, setSelectedLocation] = useState('');

  // Debounce search term
  useEffect(() => {
    const timer = setTimeout(() => {
      setDebouncedSearchTerm(searchTerm);
    }, 300);
    return () => clearTimeout(timer);
  }, [searchTerm]);

  const { data, isLoading, isError } = useFacilities({
    page,
    size: 10,
    search: debouncedSearchTerm || undefined,
    location: selectedLocation || undefined,
  });

  const { data: locationsData, isLoading: isLoadingLocations } = useDistinctLocations();

  const deleteMutation = useDeleteFacility();

  const handleDelete = (id: number) => {
    if (window.confirm('Are you sure you want to delete this facility?')) {
      deleteMutation.mutate(id);
    }
  };

  const columns = [
    { key: 'facilityCode', header: 'Facility Code' },
    { key: 'name', header: 'Name' },
    { key: 'location', header: 'Location' },
    {
      key: 'capacity',
      header: 'Capacity',
      render: (value: number) => value?.toLocaleString() ?? '-',
    },
    {
      key: 'availableBeds',
      header: 'Available Beds',
      render: (value: number) => value?.toLocaleString() ?? '-',
    },
    {
      key: 'actions',
      header: 'Actions',
      render: (_: unknown, row: any) => (
        <div className="flex items-center gap-2">
          <button
            onClick={() => onFacilityModalOpen(row)}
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
        <h1 className="text-2xl font-bold text-slate-900">Facilities</h1>
        <button
          onClick={() => onFacilityModalOpen()}
          className="px-4 py-2 bg-primary-600 text-white rounded-xl hover:bg-primary-700 transition-colors"
        >
          Add Facility
        </button>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200">
        <div className="p-4 border-b border-slate-200 flex flex-col sm:flex-row gap-3">
          <input
            type="text"
            placeholder="Search facilities..."
            className="flex-1 px-3 py-2 rounded-xl border border-slate-300 focus:ring-2 focus:ring-primary-500 md:w-64"
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
          />
          <select
            value={selectedLocation}
            onChange={(e) => setSelectedLocation(e.target.value)}
            className="px-3 py-2 rounded-xl border border-slate-300 bg-white focus:ring-2 focus:ring-primary-500"
            disabled={isLoadingLocations}
          >
            <option value="">All Locations</option>
            {locationsData?.map((location) => (
              <option key={location} value={location}>{location}</option>
            ))}
          </select>
        </div>

        <Table
          columns={columns}
          data={data?.content ?? []}
          loading={isLoading}
          emptyMessage="No facilities found"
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
          Failed to load facilities. Please try again.
        </div>
      )}
    </motion.div>
  );
}