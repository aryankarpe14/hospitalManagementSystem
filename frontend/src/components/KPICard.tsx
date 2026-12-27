import { FC, createElement } from 'react';
import { cn } from '@/lib/utils';
import { motion } from 'framer-motion';
import type { LucideIcon } from 'lucide-react';

interface KPICardProps {
  title: string;
  value: number | string;
  change?: number | string;
  icon: LucideIcon;
  color?: 'primary' | 'secondary' | 'success' | 'warning' | 'danger';
  delay?: number;
}

const colorMap = {
  primary: 'text-primary-600 border-primary-100',
  secondary: 'text-secondary-600 border-secondary-100',
  success: 'text-success-600 border-success-100',
  warning: 'text-warning-600 border-warning-100',
  danger: 'text-danger-600 border-danger-100',
};

const KPICard: FC<KPICardProps> = ({
  title,
  value,
  change,
  icon: Icon,
  color = 'primary',
  delay = 0,
}) => {
  return (
    <motion.div
      initial={{ opacity: 0, y: 20, rotate: -2 }}
      animate={{ opacity: 1, y: 0, rotate: 0 }}
      transition={{ delay, duration: 0.4, type: 'spring', stiffness: 100 }}
      className="bg-white rounded-xl shadow-sm border p-6 hover:shadow-md transition-shadow"
    >
      <div className="flex items-start justify-between">
        <div className="space-y-1">
          <p className="text-sm font-medium text-slate-500">{title}</p>
          <h3 className="text-2xl font-bold text-slate-900">{value}</h3>
          {change !== undefined && (
            <p
              className={cn(
                'text-xs font-medium',
                typeof change === 'number' && change >= 0 ? 'text-success-600' : 'text-danger-600'
              )}
            >
              {typeof change === 'number' && change >= 0 ? '+' : ''}
              {change}
            </p>
          )}
        </div>
        <div className={cn('w-12 h-12 rounded-xl flex items-center justify-center', colorMap[color])}>
          {createElement(Icon, { size: 24, strokeWidth: 2 })}
        </div>
      </div>
    </motion.div>
  );
};

export default KPICard;