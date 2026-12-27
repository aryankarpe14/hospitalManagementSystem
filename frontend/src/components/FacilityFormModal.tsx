import { FC, useEffect } from 'react';
import { useForm } from 'react-hook-form';
import { z } from 'zod';
import { zodResolver } from '@hookform/resolvers/zod';
import { Modal, Button, Input } from '@/components';
import { useCreateFacility, useUpdateFacility } from '@/hooks/useApi';
import { Facility } from '@/types';
import { Save } from 'lucide-react';

const facilitySchema = z.object({
  facilityCode: z.string().min(1, 'Facility code is required').max(20, 'Facility code must be at most 20 characters'),
  name: z.string().min(1, 'Name is required').max(100, 'Name must be at most 100 characters'),
  location: z.string().max(100, 'Location must be at most 100 characters'),
  capacity: z.number().min(0, 'Capacity must be at least 0'),
  availableBeds: z.number().min(0, 'Available beds must be at least 0'),
});

type FacilityFormData = z.infer<typeof facilitySchema>;

interface FacilityFormModalProps {
  open: boolean;
  onClose: () => void;
  initialData?: Facility;
}

const FacilityFormModal: FC<FacilityFormModalProps> = ({ open, onClose, initialData }) => {
  const isEditing = !!initialData;

  const {
    register,
    handleSubmit,
    formState: { errors, isSubmitting },
    reset,
  } = useForm<FacilityFormData>({
    resolver: zodResolver(facilitySchema),
    defaultValues: {
      facilityCode: '',
      name: '',
      location: '',
      capacity: 0,
      availableBeds: 0,
    },
  });

  const createMutation = useCreateFacility();
  const updateMutation = useUpdateFacility();

  useEffect(() => {
    if (initialData) {
      reset({
        facilityCode: initialData.facilityCode,
        name: initialData.name,
        location: initialData.location || '',
        capacity: initialData.capacity,
        availableBeds: initialData.availableBeds,
      });
    } else {
      reset({
        facilityCode: '',
        name: '',
        location: '',
        capacity: 0,
        availableBeds: 0,
      });
    }
  }, [initialData, reset]);

  const onSubmit = async (data: FacilityFormData) => {
    try {
      if (isEditing && initialData) {
        await updateMutation.mutateAsync({ id: initialData.id, facility: data });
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
      title={isEditing ? 'Edit Facility' : 'Add Facility'}
      size="md"
    >
      <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input
            label="Facility Code"
            {...register('facilityCode')}
            error={errors.facilityCode?.message}
            placeholder="e.g., FAC001"
          />
          <Input
            label="Name"
            {...register('name')}
            error={errors.name?.message}
            placeholder="Facility name"
          />
        </div>

        <Input
          label="Location"
          {...register('location')}
          error={errors.location?.message}
          placeholder="Location description"
        />

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input
            label="Capacity"
            type="number"
            {...register('capacity', { valueAsNumber: true })}
            error={errors.capacity?.message}
            placeholder="Total capacity"
          />
          <Input
            label="Available Beds"
            type="number"
            {...register('availableBeds', { valueAsNumber: true })}
            error={errors.availableBeds?.message}
            placeholder="Available beds"
          />
        </div>

        <div className="flex justify-end gap-3 pt-4">
          <Button type="button" variant="outline" onClick={onClose}>
            Cancel
          </Button>
          <Button type="submit" loading={isSubmitting || createMutation.isPending || updateMutation.isPending}>
            <Save className="w-4 h-4 mr-2" />
            {isEditing ? 'Update Facility' : 'Create Facility'}
          </Button>
        </div>
      </form>
    </Modal>
  );
};

export default FacilityFormModal;