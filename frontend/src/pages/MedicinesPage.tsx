import { useState, useEffect } from 'react';
import { Table } from '@/components';
import { useMedicines, useLowStockMedicines, useExpiringSoonMedicines, useMedicinesByCategory, useDeleteMedicine } from '@/hooks/useApi';
import { Trash2, Edit, Filter } from 'lucide-react';
import { motion } from 'framer-motion';

interface MedicinesPageProps {
  onMedicineModalOpen: (data?: any) => void;
}

type MedicinesView = 'all' | 'low-stock' | 'expiring-soon' | 'category';

export default function MedicinesPage({ onMedicineModalOpen }: MedicinesPageProps) {
  const [page, setPage] = useState(0);
  const [searchTerm, setSearchTerm] = useState('');
  const [debouncedSearchTerm, setDebouncedSearchTerm] = useState('');
  const [activeView, setActiveView] = useState<MedicinesView>('all');
  const [selectedCategory, setSelectedCategory] = useState<string>('');

  // Debounce search term
  useEffect(() => {
    const timer = setTimeout(() => {
      setDebouncedSearchTerm(searchTerm);
    }, 300);
    return () => clearTimeout(timer);
  }, [searchTerm]);

  // Get unique categories for filter
  const categories = ['Tablet', 'Injection', 'Capsule', 'Liquid', 'Cream', 'Syrup', 'Other'];

  // Fetch data based on active view
  const { data, isLoading, isError } = useMedicines({
    page,
    size: 10,
    search: debouncedSearchTerm || undefined,
  });

  const { data: lowStockData, isLoading: isLoadingLowStock } = useLowStockMedicines();
  const { data: expiringSoonData, isLoading: isLoadingExpiringSoon } = useExpiringSoonMedicines();
  const { data: categoryData, isLoading: isLoadingCategory } = useMedicinesByCategory(selectedCategory, { page, size: 10 });

  const deleteMutation = useDeleteMedicine();

  const handleDelete = (id: number) => {
    if (window.confirm('Are you sure you want to delete this medicine?')) {
      deleteMutation.mutate(id);
    }
  };

  // Determine which data and loading state to use
  const viewData = activeView === 'low-stock' ? lowStockData :
                   activeView === 'expiring-soon' ? expiringSoonData :
                   activeView === 'category' ? categoryData : data;
  const viewLoading = activeView === 'low-stock' ? isLoadingLowStock :
                        activeView === 'expiring-soon' ? isLoadingExpiringSoon :
                        activeView === 'category' ? isLoadingCategory :
                        isLoading;

  const columns = [
    { key: 'medicineCode', header: 'Code' },
    { key: 'name', header: 'Name' },
    { key: 'category', header: 'Category', hideOnMobile: true },
    {
      key: 'price',
      header: 'Price',
      render: (value: number) => `$${value.toFixed(2)}`,
    },
    {
      key: 'quantity',
      header: 'Quantity',
      render: (value: number) => (
        <span className={value < 10 ? 'text-danger-600 font-medium' : ''}>
          {value.toLocaleString()}
        </span>
      ),
    },
    {
      key: 'expiryDate',
      header: 'Expiry Date',
      hideOnMobile: true,
      render: (value: string) => new Date(value).toLocaleDateString(),
    },
    {
      key: 'actions',
      header: 'Actions',
      render: (_: any, row: any) => (
        <div className="flex items-center gap-2">
          <button
            onClick={() => onMedicineModalOpen(row)}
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
        <h1 className="text-2xl font-bold text-slate-900">Medicines</h1>
        <button
          onClick={() => onMedicineModalOpen()}
          className="px-4 py-2 bg-primary-600 text-white rounded-xl hover:bg-primary-700 transition-colors"
        >
          Add Medicine
        </button>
      </div>

      <div className="bg-white rounded-xl shadow-sm border border-slate-200">
        <div className="flex flex-col items-stretch sm:flex-row sm:items-center gap-3 p-4 border-b border-slate-200">
          {/* View Tabs */}
          <div className="flex gap-2">
            <button
              onClick={() => { setActiveView('all'); setPage(0); }}
              className={`px-3 py-2 text-sm font-medium rounded-lg transition-colors ${
                activeView === 'all'
                  ? 'bg-primary-100 text-primary-700'
                  : 'text-slate-600 hover:bg-slate-100'
              }`}
            >
              All Medicines
            </button>
            <button
              onClick={() => { setActiveView('low-stock'); setPage(0); }}
              className={`px-3 py-2 text-sm font-medium rounded-lg transition-colors ${
                activeView === 'low-stock'
                  ? 'bg-danger-100 text-danger-700'
                  : 'text-slate-600 hover:bg-slate-100'
              }`}
            >
              Low Stock
            </button>
            <button
              onClick={() => { setActiveView('expiring-soon'); setPage(0); }}
              className={`px-3 py-2 text-sm font-medium rounded-lg transition-colors ${
                activeView === 'expiring-soon'
                  ? 'bg-orange-100 text-orange-700'
                  : 'text-slate-600 hover:bg-slate-100'
              }`}
            >
              Expiring Soon
            </button>
            {selectedCategory && (
              <button
                onClick={() => setActiveView('category')}
                className={`px-3 py-2 text-sm font-medium rounded-lg transition-colors ${
                  activeView === 'category'
                    ? 'bg-secondary-100 text-secondary-700'
                    : 'text-slate-600 hover:bg-slate-100'
                }`}
              >
                {selectedCategory}
              </button>
            )}
          </div>

          {/* Category Filter (only shown when "All Medicines" is active) */}
          {activeView === 'all' && (
            <div className="flex items-center gap-3">
              <Filter className="w-4 h-4 text-slate-500" />
              <select
                value={selectedCategory}
                onChange={(e) => {
                  setSelectedCategory(e.target.value);
                  setActiveView(e.target.value ? 'category' : 'all');
                  setPage(0);
                }}
                className="px-3 py-2 rounded-lg border border-slate-300 bg-white text-sm focus:ring-2 focus:ring-primary-500"
              >
                <option value="">All Categories</option>
                {categories.map(cat => (
                  <option key={cat} value={cat}>{cat}</option>
                ))}
              </select>
            </div>
          )}

          {/* Search */}
          <div>
            <input
              type="text"
              placeholder="Search medicines..."
              className="w-full md:w-64 px-3 py-2 rounded-xl border border-slate-300 focus:ring-2 focus:ring-primary-500"
              value={searchTerm}
              onChange={(e) => setSearchTerm(e.target.value)}
            />
          </div>
        </div>

        <Table
          columns={columns}
          data={viewData?.content ?? []}
          loading={viewLoading}
          emptyMessage={
            activeView === 'low-stock'
              ? 'No low stock medicines'
              : activeView === 'category'
                ? `No medicines in ${selectedCategory} category`
                : 'No medicines found'
          }
          pagination={{
            page,
            size: viewData?.size ?? 10,
            totalElements: viewData?.totalElements ?? 0,
            totalPages: viewData?.totalPages ?? 0,
            onPageChange: setPage,
          }}
        />
      </div>

      {isError && !viewLoading && (
        <div className="text-center py-8 text-danger-600">
          Failed to load medicines. Please try again.
        </div>
      )}
    </motion.div>
  );
}