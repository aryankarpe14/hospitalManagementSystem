import { FC, useEffect } from 'react';
import { useForm } from 'react-hook-form';
import { z } from 'zod';
import { zodResolver } from '@hookform/resolvers/zod';
import { Modal, Button, Input } from '@/components';
import { useCreateLabFacility, useUpdateLabFacility } from '@/hooks/useApi';
import { LabFacility } from '@/types';
import { Save } from 'lucide-react';

const labFacilitySchema = z.object({
  labCode: z.string().min(1, 'Lab code is required').max(20, 'Lab code must be at most 20 characters'),
  name: z.string().min(1, 'Name is required').max(100, 'Name must be at most 100 characters'),
  location: z.string().max(100, 'Location must be at most 100 characters').optional(),
  testType: z.string().max(50, 'Test type must be at most 50 characters').optional(),
  availableTests: z.string().max(200, 'Available tests must be at most 200 characters').optional(),
  turnAroundTime: z.string().max(50, 'Turnaround time must be at most 50 characters').optional(),
});

type LabFacilityFormData = z.infer<typeof labFacilitySchema>;

interface LabFacilityFormModalProps {
  open: boolean;
  onClose: () => void;
  initialData?: LabFacility;
}

const LabFacilityFormModal: FC<LabFacilityFormModalProps> = ({ open, onClose, initialData }) => {
  const isEditing = !!initialData;

  const {
    register,
    handleSubmit,
    formState: { errors, isSubmitting },
    reset,
  } = useForm<LabFacilityFormData>({
    resolver: zodResolver(labFacilitySchema),
    defaultValues: {
      labCode: '',
      name: '',
      location: '',
      testType: '',
      availableTests: '',
      turnAroundTime: '',
    },
  });

  const createMutation = useCreateLabFacility();
  const updateMutation = useUpdateLabFacility();

  useEffect(() => {
    if (initialData) {
      reset({
        labCode: initialData.labCode,
        name: initialData.name,
        location: initialData.location || '',
        testType: initialData.testType || '',
        availableTests: initialData.availableTests || '',
        turnAroundTime: initialData.turnAroundTime || '',
      });
    } else {
      reset({
        labCode: '',
        name: '',
        location: '',
        testType: '',
        availableTests: '',
        turnAroundTime: '',
      });
    }
  }, [initialData, reset]);

  const onSubmit = async (data: LabFacilityFormData) => {
    try {
      if (isEditing && initialData) {
        await updateMutation.mutateAsync({ id: initialData.id, labFacility: data });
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
      title={isEditing ? 'Edit Lab Facility' : 'Add Lab Facility'}
      size="md"
    >
      <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input
            label="Lab Code"
            {...register('labCode')}
            error={errors.labCode?.message}
            placeholder="e.g., LAB001"
          />
          <Input
            label="Name"
            {...register('name')}
            error={errors.name?.message}
            placeholder="Lab name"
          />
        </div>

        <Input
          label="Location"
          {...register('location')}
          error={errors.location?.message}
          placeholder="Lab location"
        />

        <Input
          label="Test Type"
          {...register('testType')}
          error={errors.testType?.message}
          placeholder="e.g., Radiology, Haematology"
        />

        <Input
          label="Available Tests"
          {...register('availableTests')}
          error={errors.availableTests?.message}
          placeholder="X-ray, MRI, Blood Tests"
        />

        <Input
          label="Turnaround Time"
          {...register('turnAroundTime')}
          error={errors.turnAroundTime?.message}
          placeholder="e.g., 1-2 hours"
        />

        <div className="flex justify-end gap-3 pt-4">
          <Button type="button" variant="outline" onClick={onClose}>
            Cancel
          </Button>
          <Button type="submit" loading={isSubmitting || createMutation.isPending || updateMutation.isPending}>
            <Save className="w-4 h-4 mr-2" />
            {isEditing ? 'Update Lab Facility' : 'Create Lab Facility'}
          </Button>
        </div>
      </form>
    </Modal>
  );
};

export default LabFacilityFormModal;