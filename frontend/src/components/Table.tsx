import { cn } from '@/lib/utils';
import { ChevronLeft, ChevronRight, ArrowUpDown, Edit, Trash2, ChevronDown } from 'lucide-react';
import { Button } from '@/components';
import { motion } from 'framer-motion';
import { useState } from 'react';

interface TableColumn<T> {
  key: keyof T | string;
  header: string;
  sortable?: boolean;
  render?: (value: any, row: T) => React.ReactNode;
  className?: string;
  width?: string;
  align?: 'left' | 'center' | 'right';
  mobileLabel?: string;
  hideOnMobile?: boolean;
}

interface TableProps<T> {
  columns: TableColumn<T>[];
  data: T[];
  loading?: boolean;
  emptyMessage?: string;
  onSort?: (key: string, direction: 'asc' | 'desc') => void;
  pagination?: {
    page: number;
    size: number;
    totalElements: number;
    totalPages: number;
    onPageChange: (page: number) => void;
  };
  actions?: {
    onEdit?: (row: T) => void;
    onDelete?: (row: T) => void;
  };
}

const HEADER_BASE =
  'px-4 py-3 text-xs font-semibold text-slate-600 uppercase tracking-wider whitespace-nowrap';
const CELL_BASE = 'px-4 py-3 text-sm text-slate-900';

const Table = function Table<T>({
  columns,
  data,
  loading,
  emptyMessage = 'No data available',
  onSort,
  pagination,
  actions,
}: TableProps<T>) {
  const [expanded, setExpanded] = useState<number | null>(null);
  const alignClass = (align?: 'left' | 'center' | 'right') =>
    align === 'center' ? 'text-center' : align === 'right' ? 'text-right' : 'text-left';

  if (loading) {
    return (
      <div className="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden">
        <div className="p-6">
          <div className="animate-pulse space-y-4">
            <div className="h-4 bg-slate-200 rounded w-1/4" />
            <div className="space-y-3">
              {[...Array(5)].map((_, i) => (
                <div key={i} className="flex space-x-4">
                  <div className="h-4 bg-slate-200 rounded w-1/6" />
                  <div className="h-4 bg-slate-200 rounded w-1/6" />
                  <div className="h-4 bg-slate-200 rounded w-1/6" />
                  <div className="h-4 bg-slate-200 rounded w-1/6" />
                </div>
              ))}
            </div>
          </div>
        </div>
      </div>
    );
  }

  if (data.length === 0) {
    return (
      <div className="bg-white rounded-xl shadow-sm border border-slate-200">
        <div className="p-12 text-center">
          <p className="text-slate-500 text-sm">{emptyMessage}</p>
        </div>
      </div>
    );
  }

  const primaryColumns = columns.filter((c) => !c.hideOnMobile);
  const hiddenColumns = columns.filter((c) => c.hideOnMobile);

  return (
    <div className="bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden">
      {/* Desktop / Tablet table */}
      <div className="hidden md:block overflow-x-auto">
        <table className="w-full table-auto">
          <thead>
            <tr className="bg-slate-50 border-b border-slate-200">
              {columns.map((column) => (
                <th
                  key={column.key as string}
                  className={cn(HEADER_BASE, alignClass(column.align), column.className)}
                  style={column.width ? { width: column.width } : undefined}
                >
                  <div className="flex items-center gap-2">
                    <span>{column.header}</span>
                    {column.sortable && onSort && (
                      <button
                        onClick={() => onSort(column.key as string, 'asc')}
                        className="p-1 hover:bg-slate-200 rounded"
                        aria-label={`Sort by ${column.header}`}
                      >
                        <ArrowUpDown className="w-3 h-3 text-slate-400" />
                      </button>
                    )}
                  </div>
                </th>
              ))}
              {actions && (actions.onEdit || actions.onDelete) && (
                <th className={cn(HEADER_BASE, 'text-center')}>Actions</th>
              )}
            </tr>
          </thead>
          <tbody className="divide-y divide-slate-200">
            {data.map((row, rowIndex) => (
              <motion.tr
                key={rowIndex}
                initial={{ opacity: 0 }}
                animate={{ opacity: 1 }}
                transition={{ delay: rowIndex * 0.02 }}
                className="hover:bg-slate-50 transition-colors"
              >
                {columns.map((column) => (
                  <td
                    key={column.key as string}
                    className={cn(CELL_BASE, alignClass(column.align), column.className)}
                    style={column.width ? { width: column.width } : undefined}
                  >
                    {column.render ? column.render((row as any)[column.key], row) : ((row as any)[column.key])}
                  </td>
                ))}
                {actions && (actions.onEdit || actions.onDelete) && (
                  <td className={cn(CELL_BASE, 'text-center')}>
                    <div className="flex items-center justify-center gap-2">
                      {actions.onEdit && (
                        <button
                          onClick={() => actions.onEdit!(row)}
                          className="p-2 text-slate-600 hover:text-primary-600 hover:bg-slate-100 rounded transition-colors"
                          aria-label="Edit"
                        >
                          <Edit className="w-4 h-4" />
                        </button>
                      )}
                      {actions.onDelete && (
                        <button
                          onClick={() => actions.onDelete!(row)}
                          className="p-2 text-slate-600 hover:text-danger-600 hover:bg-slate-100 rounded transition-colors"
                          aria-label="Delete"
                        >
                          <Trash2 className="w-4 h-4" />
                        </button>
                      )}
                    </div>
                  </td>
                )}
              </motion.tr>
            ))}
          </tbody>
        </table>
      </div>

      {/* Mobile card layout */}
      <div className="md:hidden divide-y divide-slate-200">
        {data.map((row, rowIndex) => {
          const isExpanded = expanded === rowIndex;
          return (
            <motion.div
              key={rowIndex}
              initial={{ opacity: 0 }}
              animate={{ opacity: 1 }}
              transition={{ delay: rowIndex * 0.02 }}
              className="p-4 hover:bg-slate-50 transition-colors"
            >
              <div className="flex items-start justify-between gap-3">
                <div className="flex-1 min-w-0 space-y-1">
                  {primaryColumns.map((column) => (
                    <div key={column.key as string} className="flex items-baseline gap-2 min-w-0">
                      <span className="text-xs font-semibold text-slate-500 uppercase tracking-wider shrink-0">
                        {column.mobileLabel || column.header}
                      </span>
                      <span className="text-sm text-slate-900 truncate">
                        {column.render
                          ? column.render((row as any)[column.key], row)
                          : (row as any)[column.key]}
                      </span>
                    </div>
                  ))}
                </div>
                <div className="flex items-center gap-1 shrink-0">
                  {actions?.onEdit && (
                    <button
                      onClick={() => actions.onEdit!(row)}
                      className="p-2 text-slate-600 hover:text-primary-600 hover:bg-slate-100 rounded transition-colors"
                      aria-label="Edit"
                    >
                      <Edit className="w-4 h-4" />
                    </button>
                  )}
                  {actions?.onDelete && (
                    <button
                      onClick={() => actions.onDelete!(row)}
                      className="p-2 text-slate-600 hover:text-danger-600 hover:bg-slate-100 rounded transition-colors"
                      aria-label="Delete"
                    >
                      <Trash2 className="w-4 h-4" />
                    </button>
                  )}
                  {hiddenColumns.length > 0 && (
                    <button
                      onClick={() => setExpanded(isExpanded ? null : rowIndex)}
                      className="p-2 text-slate-600 hover:text-primary-600 hover:bg-slate-100 rounded transition-colors"
                      aria-label={isExpanded ? 'Collapse details' : 'Expand details'}
                    >
                      <ChevronDown
                        className={cn('w-4 h-4 transition-transform', isExpanded && 'rotate-180')}
                      />
                    </button>
                  )}
                </div>
              </div>

              {isExpanded && hiddenColumns.length > 0 && (
                <div className="mt-3 pt-3 border-t border-slate-100 space-y-1">
                  {hiddenColumns.map((column) => (
                    <div key={column.key as string} className="flex items-baseline gap-2 min-w-0">
                      <span className="text-xs font-semibold text-slate-500 uppercase tracking-wider shrink-0">
                        {column.mobileLabel || column.header}
                      </span>
                      <span className="text-sm text-slate-900 break-words">
                        {column.render
                          ? column.render((row as any)[column.key], row)
                          : (row as any)[column.key]}
                      </span>
                    </div>
                  ))}
                </div>
              )}
            </motion.div>
          );
        })}
      </div>

      {/* Pagination */}
      {pagination && (
        <div className="flex flex-col sm:flex-row justify-between items-center gap-3 px-4 py-3 bg-slate-50 border-t border-slate-200">
          <p className="text-sm text-slate-600 text-center sm:text-left">
            {pagination.totalElements === 0
              ? 'No records'
              : `Showing ${pagination.page * pagination.size + 1} to ${Math.min(
                  (pagination.page + 1) * pagination.size,
                  pagination.totalElements
                )} of ${pagination.totalElements} records`}
          </p>
          <div className="flex items-center gap-2">
            <Button
              variant="outline"
              size="sm"
              onClick={() => pagination.onPageChange(pagination.page - 1)}
              disabled={pagination.page === 0}
            >
              <ChevronLeft className="w-4 h-4" />
              Previous
            </Button>
            <Button
              variant="outline"
              size="sm"
              onClick={() => pagination.onPageChange(pagination.page + 1)}
              disabled={pagination.page >= pagination.totalPages - 1}
            >
              Next
              <ChevronRight className="w-4 h-4" />
            </Button>
          </div>
        </div>
      )}
    </div>
  );
};

export default Table;