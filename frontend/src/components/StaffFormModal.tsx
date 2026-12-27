import { FC, useEffect } from 'react';
import { useForm } from 'react-hook-form';
import { z } from 'zod';
import { zodResolver } from '@hookform/resolvers/zod';
import { Modal, Button, Input } from '@/components';
import { useCreateStaff, useUpdateStaff } from '@/hooks/useApi';
import { Staff } from '@/types';
import { Save } from 'lucide-react';

const staffSchema = z.object({
  staffId: z.string().min(1, 'Staff ID is required').max(20, 'Staff ID must be at most 20 characters'),
  name: z.string().min(1, 'Name is required').max(100, 'Name must be at most 100 characters'),
  sex: z.enum(['MALE', 'FEMALE', 'OTHER']),
  salary: z.number().min(0, 'Salary must be at least 0'),
  designation: z.string().min(1, 'Designation is required').max(100, 'Designation must be at most 100 characters'),
  department: z.string().min(1, 'Department is required').max(100, 'Department must be at most 100 characters'),
});

type StaffFormData = z.infer<typeof staffSchema>;

interface StaffFormModalProps {
  open: boolean;
  onClose: () => void;
  initialData?: Staff;
}

const StaffFormModal: FC<StaffFormModalProps> = ({ open, onClose, initialData }) => {
  const isEditing = !!initialData;

  const {
    register,
    handleSubmit,
    formState: { errors, isSubmitting },
    reset,
  } = useForm<StaffFormData>({
    resolver: zodResolver(staffSchema),
    defaultValues: {
      staffId: '',
      name: '',
      sex: 'OTHER',
      salary: 0,
      designation: '',
      department: '',
    },
  });

  const createMutation = useCreateStaff();
  const updateMutation = useUpdateStaff();

  useEffect(() => {
    if (initialData) {
      reset({
        staffId: initialData.staffId,
        name: initialData.name,
        sex: (initialData.sex as 'MALE' | 'FEMALE' | 'OTHER') || 'OTHER',
        salary: initialData.salary,
        designation: initialData.designation,
        department: initialData.department,
      });
    } else {
      reset({
        staffId: '',
        name: '',
        sex: 'OTHER',
        salary: 0,
        designation: '',
        department: '',
      });
    }
  }, [initialData, reset]);

  const onSubmit = async (data: StaffFormData) => {
    try {
      if (isEditing && initialData) {
        await updateMutation.mutateAsync({ id: initialData.id, staff: data });
      } else {
        await createMutation.mutateAsync(data);
      }
      onClose();
    } catch {
      // Error is handled in the mutation
    }
  };

  return (
    <Modal
      open={open}
      onClose={onClose}
      title={isEditing ? 'Edit Staff' : 'Add Staff'}
      size="md"
    >
      <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input
            label="Staff ID"
            {...register('staffId')}
            error={errors.staffId?.message}
            placeholder="e.g., STF001"
          />
          <Input
            label="Name"
            {...register('name')}
            error={errors.name?.message}
            placeholder="Staff name"
          />
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <div>
            <label className="block text-sm font-medium text-slate-700 mb-1">Sex</label>
            <select
              {...register('sex')}
              className="w-full px-3 py-2.5 rounded-xl border border-slate-300 bg-white text-slate-900 focus:ring-2 focus:ring-primary-500"
            >
              <option value="MALE">Male</option>
              <option value="FEMALE">Female</option>
              <option value="OTHER">Other</option>
            </select>
          </div>

          <Input
            label="Salary"
            type="number"
            step="0.01"
            {...register('salary', { valueAsNumber: true })}
            error={errors.salary?.message}
            placeholder="Annual salary"
          />
        </div>

        <Input
          label="Designation"
          {...register('designation')}
          error={errors.designation?.message}
          placeholder="e.g., Nurse, Doctor"
        />

        <Input
          label="Department"
          {...register('department')}
          error={errors.department?.message}
          placeholder="e.g., Medical, Surgery"
        />

        <div className="flex justify-end gap-3 pt-4">
          <Button type="button" variant="outline" onClick={onClose}>
            Cancel
          </Button>
          <Button type="submit" loading={isSubmitting || createMutation.isPending || updateMutation.isPending}>
            <Save className="w-4 h-4 mr-2" />
            {isEditing ? 'Update Staff' : 'Create Staff'}
          </Button>
        </div>
      </form>
    </Modal>
  );
};

export default StaffFormModal;