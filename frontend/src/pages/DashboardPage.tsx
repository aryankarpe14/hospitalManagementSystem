import { useDashboardSummary } from '@/hooks/useApi';
import { KPICard } from '@/components';
import { Users, UserCheck, Activity, Calendar, Stethoscope, Hospital } from 'lucide-react';
import { motion } from 'framer-motion';

export default function DashboardPage() {
  const { data, isLoading, error } = useDashboardSummary();

  if (isLoading) {
    return (
      <div className="p-6">
        <motion.div
          initial={{ opacity: 0 }}
          animate={{ opacity: 1 }}
          className="space-y-6"
        >
          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
            {[...Array(4)].map((_, i) => (
              <motion.div
                key={i}
                initial={{ opacity: 0, y: 20 }}
                animate={{ opacity: 1, y: 0 }}
                transition={{ delay: i * 0.1 }}
                className="bg-white rounded-xl shadow-sm border border-slate-200 p-6"
              >
                <div className="h-4 w-4 bg-slate-200 rounded mb-4" />
                <div className="h-4 w-2/3 bg-slate-200 rounded mb-2" />
                <div className="h-4 w-1/2 bg-slate-200 rounded" />
              </motion.div>
            ))}
          </div>
        </motion.div>
      </div>
    );
  }

  if (error) {
    return (
      <div className="p-6">
        <div className="bg-danger-50 border border-danger-200 rounded-xl p-6">
          <h3 className="text-danger-800 font-medium">Error loading dashboard</h3>
          <p className="text-danger-600 text-sm mt-1">
            Unable to fetch summary data. Please try again later.
          </p>
        </div>
      </div>
    );
  }

  const stats = data || {
    totalPatients: 0,
    totalDoctors: 0,
    totalStaff: 0,
    totalMedicines: 0,
    totalFacilities: 0,
    totalLabFacilities: 0,
    totalInventoryQuantity: 0,
    lowStockCount: 0,
  };

  return (
    <motion.div
      initial={{ opacity: 0 }}
      animate={{ opacity: 1 }}
      transition={{ staggerChildren: 0.1, delayChildren: 0.2 }}
      className="p-4 md:p-6"
    >
      <motion.div
        initial={{ opacity: 0, y: -20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.5 }}
        className="mb-8"
      >
        <h1 className="text-3xl font-bold text-slate-900 mb-2">
          Hospital Dashboard
        </h1>
        <p className="text-slate-600">
          Overview of hospital operations and statistics
        </p>
      </motion.div>

      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.6 }}
        className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6 mb-8"
      >
        <KPICard
          title="Total Patients"
          value={stats.totalPatients}
          icon={Users}
          color="primary"
        />
        <KPICard
          title="Total Doctors"
          value={stats.totalDoctors}
          icon={UserCheck}
          color="secondary"
        />
        <KPICard
          title="Total Staff"
          value={stats.totalStaff}
          icon={Activity}
          color="success"
        />
        <KPICard
          title="Total Medicines"
          value={stats.totalMedicines}
          icon={Stethoscope}
          change={stats.lowStockCount > 0 ? `${stats.lowStockCount} low stock` : 'All in stock'}
          color={stats.lowStockCount > 0 ? 'danger' : 'success'}
        />
      </motion.div>

      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.6, delay: 0.1 }}
        className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-8"
      >
        <KPICard
          title="Facilities"
          value={stats.totalFacilities}
          icon={Hospital}
          color="primary"
        />
        <KPICard
          title="Lab Facilities"
          value={stats.totalLabFacilities}
          icon={Calendar}
          color="secondary"
        />
      </motion.div>

      <motion.div
        initial={{ opacity: 0, y: 20 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.6, delay: 0.1 }}
        className="bg-white rounded-xl shadow-sm border border-slate-200 p-6"
      >
        <h2 className="text-xl font-semibold text-slate-900 mb-4">
          Quick Actions
        </h2>
        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
          <a
            href="/patients"
            className="p-4 border border-slate-200 rounded-lg hover:border-primary-300 transition-colors"
          >
            <h3 className="font-medium text-slate-900">Manage Patients</h3>
            <p className="text-sm text-slate-500 mt-1">
              View, add, edit, or remove patient records
            </p>
          </a>
          <a
            href="/doctors"
            className="p-4 border border-slate-200 rounded-lg hover:border-primary-300 transition-colors"
          >
            <h3 className="font-medium text-slate-900">Manage Doctors</h3>
            <p className="text-sm text-slate-500 mt-1">
              View, add, edit, or remove doctor records
            </p>
          </a>
          <a
            href="/staff"
            className="p-4 border border-slate-200 rounded-lg hover:border-primary-300 transition-colors"
          >
            <h3 className="font-medium text-slate-900">Manage Staff</h3>
            <p className="text-sm text-slate-500 mt-1">
              Manage hospital employees and departments
            </p>
          </a>
          <a
            href="/facilities"
            className="p-4 border border-slate-200 rounded-lg hover:border-primary-300 transition-colors"
          >
            <h3 className="font-medium text-slate-900">Manage Facilities</h3>
            <p className="text-sm text-slate-500 mt-1">
              Hospital wards, rooms and equipment
            </p>
          </a>
          <a
            href="/lab-facilities"
            className="p-4 border border-slate-200 rounded-lg hover:border-primary-300 transition-colors"
          >
            <h3 className="font-medium text-slate-900">Laboratory</h3>
            <p className="text-sm text-slate-500 mt-1">
              Manage lab tests and facilities
            </p>
          </a>
          <a
            href="/medicines"
            className="p-4 border border-slate-200 rounded-lg hover:border-primary-300 transition-colors"
          >
            <h3 className="font-medium text-slate-900">Manage Medicines</h3>
            <p className="text-sm text-slate-500 mt-1">
              Track inventory and manage medicine records
            </p>
          </a>
        </div>
      </motion.div>
    </motion.div>
  );
}