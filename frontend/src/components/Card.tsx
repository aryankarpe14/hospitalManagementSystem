import { FC, ReactNode } from 'react';
import { cn } from '@/lib/utils';
import { motion } from 'framer-motion';

interface CardProps {
  title?: string;
  icon?: ReactNode;
  children: ReactNode;
  className?: string;
  loading?: boolean;
  footer?: ReactNode;
}

const Card: FC<CardProps> = ({ title, icon, children, className, loading, footer }) => {
  return (
    <motion.div
      initial={{ opacity: 0, y: 20 }}
      animate={{ opacity: 1, y: 0 }}
      className={cn(
        'bg-white rounded-xl shadow-sm border border-slate-200 overflow-hidden',
        className
      )}
    >
      {title && (
        <div className="px-6 py-4 border-b border-slate-200">
          <div className="flex items-center gap-3">
            {icon && <div className="text-primary-600">{icon}</div>}
            <h3 className="text-lg font-semibold text-slate-900">{title}</h3>
          </div>
        </div>
      )}
      <div className="p-6">
        {loading ? (
          <div className="animate-pulse space-y-4">
            <div className="h-4 bg-slate-200 rounded w-3/4" />
            <div className="h-4 bg-slate-200 rounded w-1/2" />
            <div className="h-4 bg-slate-200 rounded w-5/6" />
          </div>
        ) : (
          children
        )}
      </div>
      {footer && (
        <div className="px-6 py-4 border-t border-slate-200 bg-slate-50">
          {footer}
        </div>
      )}
    </motion.div>
  );
};

export default Card;