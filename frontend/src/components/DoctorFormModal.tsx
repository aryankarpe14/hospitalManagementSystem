import { FC, useEffect } from 'react';
import { useForm } from 'react-hook-form';
import { z } from 'zod';
import { zodResolver } from '@hookform/resolvers/zod';
import { Modal, Button, Input, Select } from '@/components';
import { useCreateDoctor, useUpdateDoctor } from '@/hooks/useApi';
import { Doctor } from '@/types';
import { Save } from 'lucide-react';

const doctorSchema = z.object({
  doctorId: z.string().min(1, 'Doctor ID is required').max(20, 'Doctor ID must be at most 20 characters'),
  name: z.string().min(1, 'Name is required').max(100, 'Name must be at most 100 characters'),
  specialization: z.string().max(100, 'Specialization must be at most 100 characters').optional(),
  sex: z.enum(['MALE', 'FEMALE', 'OTHER']),
  salary: z.number().min(0, 'Salary must be at least 0'),
});

type DoctorFormData = z.infer<typeof doctorSchema>;

interface DoctorFormModalProps {
  open: boolean;
  onClose: () => void;
  initialData?: Doctor;
}

const DoctorFormModal: FC<DoctorFormModalProps> = ({ open, onClose, initialData }) => {
  const isEditing = !!initialData;

  const {
    register,
    handleSubmit,
    formState: { errors, isSubmitting },
    reset,
  } = useForm<DoctorFormData>({
    resolver: zodResolver(doctorSchema),
    defaultValues: {
      doctorId: '',
      name: '',
      specialization: '',
      sex: 'OTHER',
      salary: 0,
    },
  });

  const createMutation = useCreateDoctor();
  const updateMutation = useUpdateDoctor();

  useEffect(() => {
    if (initialData) {
      reset({
        doctorId: initialData.doctorId,
        name: initialData.name,
        specialization: initialData.specialization || '',
        sex: (initialData.sex as 'MALE' | 'FEMALE' | 'OTHER') || 'OTHER',
        salary: initialData.salary,
      });
    } else {
      reset({
        doctorId: '',
        name: '',
        specialization: '',
        sex: 'OTHER',
        salary: 0,
      });
    }
  }, [initialData, reset]);

  const onSubmit = async (data: DoctorFormData) => {
    try {
      if (isEditing && initialData) {
        await updateMutation.mutateAsync({ id: initialData.id, doctor: data });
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
      title={isEditing ? 'Edit Doctor' : 'Add Doctor'}
      size="md"
    >
      <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input
            label="Doctor ID"
            {...register('doctorId')}
            error={errors.doctorId?.message}
            placeholder="e.g., DOC001"
          />
          <Input
            label="Name"
            {...register('name')}
            error={errors.name?.message}
            placeholder="Doctor name"
          />
        </div>

        <Input
          label="Specialization"
          {...register('specialization')}
          error={errors.specialization?.message}
          placeholder="e.g., Cardiology"
        />

        <Select
          label="Sex"
          {...register('sex')}
          error={errors.sex?.message}
          options={[
            { value: 'MALE', label: 'MALE' },
            { value: 'FEMALE', label: 'FEMALE' },
            { value: 'OTHER', label: 'OTHER' },
          ]}
        />

        <Input
          label="Salary"
          type="number"
          step="0.01"
          {...register('salary', { valueAsNumber: true })}
          error={errors.salary?.message}
          placeholder="Annual salary"
        />

        <div className="flex justify-end gap-3 pt-4">
          <Button type="button" variant="outline" onClick={onClose}>
            Cancel
          </Button>
          <Button type="submit" loading={isSubmitting || createMutation.isPending || updateMutation.isPending}>
            <Save className="w-4 h-4 mr-2" />
            {isEditing ? 'Update Doctor' : 'Create Doctor'}
          </Button>
        </div>
      </form>
    </Modal>
  );
};

export default DoctorFormModal;