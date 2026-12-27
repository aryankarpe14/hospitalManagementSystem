import { FC, useEffect } from 'react';
import { useForm } from 'react-hook-form';
import { z } from 'zod';
import { zodResolver } from '@hookform/resolvers/zod';
import { Modal, Button, Input } from '@/components';
import { useCreateMedicine, useUpdateMedicine } from '@/hooks/useApi';
import { Medicine } from '@/types';
import { Save } from 'lucide-react';

const medicineSchema = z.object({
  medicineCode: z.string().min(1, 'Medicine code is required').max(20, 'Medicine code must be at most 20 characters'),
  name: z.string().min(1, 'Name is required').max(100, 'Name must be at most 100 characters'),
  category: z.string().max(50, 'Category must be at most 50 characters').optional(),
  expiryDate: z.string().min(1, 'Expiry date is required'),
  price: z.number().min(0, 'Price must be at least 0'),
  quantity: z.number().min(0, 'Quantity must be at least 0'),
});

type MedicineFormData = z.infer<typeof medicineSchema>;

interface MedicineFormModalProps {
  open: boolean;
  onClose: () => void;
  initialData?: Medicine;
}

const MedicineFormModal: FC<MedicineFormModalProps> = ({ open, onClose, initialData }) => {
  const isEditing = !!initialData;

  const {
    register,
    handleSubmit,
    formState: { errors, isSubmitting },
    reset,
  } = useForm<MedicineFormData>({
    resolver: zodResolver(medicineSchema),
    defaultValues: {
      medicineCode: '',
      name: '',
      category: '',
      expiryDate: '',
      price: 0,
      quantity: 0,
    },
  });

  const createMutation = useCreateMedicine();
  const updateMutation = useUpdateMedicine();

  useEffect(() => {
    if (initialData) {
      reset({
        medicineCode: initialData.medicineCode,
        name: initialData.name,
        category: initialData.category || '',
        expiryDate: initialData.expiryDate,
        price: initialData.price,
        quantity: initialData.quantity,
      });
    } else {
      reset({
        medicineCode: '',
        name: '',
        category: '',
        expiryDate: '',
        price: 0,
        quantity: 0,
      });
    }
  }, [initialData, reset]);

  const onSubmit = async (data: MedicineFormData) => {
    try {
      if (isEditing && initialData) {
        await updateMutation.mutateAsync({ id: initialData.id, medicine: data });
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
      title={isEditing ? 'Edit Medicine' : 'Add Medicine'}
      size="md"
    >
      <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input
            label="Medicine Code"
            {...register('medicineCode')}
            error={errors.medicineCode?.message}
            placeholder="e.g., MED001"
          />
          <Input
            label="Name"
            {...register('name')}
            error={errors.name?.message}
            placeholder="Medicine name"
          />
        </div>

        <Input
          label="Category"
          {...register('category')}
          error={errors.category?.message}
          placeholder="e.g., Tablet, Injection"
        />

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input
            label="Expiry Date"
            type="date"
            {...register('expiryDate')}
            error={errors.expiryDate?.message}
          />
          <Input
            label="Price"
            type="number"
            step="0.01"
            {...register('price', { valueAsNumber: true })}
            error={errors.price?.message}
            placeholder="Unit price"
          />
        </div>

        <Input
          label="Quantity"
          type="number"
          {...register('quantity', { valueAsNumber: true })}
          error={errors.quantity?.message}
          placeholder="Available quantity"
        />

        <div className="flex justify-end gap-3 pt-4">
          <Button type="button" variant="outline" onClick={onClose}>
            Cancel
          </Button>
          <Button type="submit" loading={isSubmitting || createMutation.isPending || updateMutation.isPending}>
            <Save className="w-4 h-4 mr-2" />
            {isEditing ? 'Update Medicine' : 'Create Medicine'}
          </Button>
        </div>
      </form>
    </Modal>
  );
};

export default MedicineFormModal;