import { FC, useEffect } from 'react';
import { useForm } from 'react-hook-form';
import { z } from 'zod';
import { zodResolver } from '@hookform/resolvers/zod';
import { Modal, Button, Input } from '@/components';
import { useCreatePatient, useUpdatePatient } from '@/hooks/useApi';
import { Patient } from '@/types';
import { Save } from 'lucide-react';

const patientSchema = z.object({
  patientId: z.string().min(1, 'Patient ID is required').max(20, 'Patient ID must be at most 20 characters'),
  name: z.string().min(1, 'Name is required').max(100, 'Name must be at most 100 characters'),
  disease: z.string().max(100, 'Disease must be at most 100 characters').optional(),
  sex: z.enum(['MALE', 'FEMALE', 'OTHER']),
  admissionStatus: z.enum(['ADMITTED', 'DISCHARGED', 'REGISTERED', 'OUTPATIENT', 'EMERGENCY']),
  age: z.number().min(0, 'Age must be at least 0').max(150, 'Age must be at most 150'),
});

type PatientFormData = z.infer<typeof patientSchema>;

interface PatientFormModalProps {
  open: boolean;
  onClose: () => void;
  initialData?: Patient;
}

const PatientFormModal: FC<PatientFormModalProps> = ({ open, onClose, initialData }) => {
  const isEditing = !!initialData;

  const {
    register,
    handleSubmit,
    formState: { errors, isSubmitting },
    reset,
  } = useForm<PatientFormData>({
    resolver: zodResolver(patientSchema),
    defaultValues: {
      patientId: '',
      name: '',
      disease: '',
      sex: 'MALE',
      admissionStatus: 'REGISTERED',
      age: 0,
    },
  });

  const createMutation = useCreatePatient();
  const updateMutation = useUpdatePatient();

  useEffect(() => {
    if (initialData) {
      const validAdmissionStatus = ['ADMITTED', 'DISCHARGED', 'REGISTERED', 'OUTPATIENT', 'EMERGENCY'].includes(initialData.admissionStatus)
        ? initialData.admissionStatus as 'ADMITTED' | 'DISCHARGED' | 'REGISTERED' | 'OUTPATIENT' | 'EMERGENCY'
        : 'REGISTERED';
      reset({
        patientId: initialData.patientId,
        name: initialData.name,
        disease: initialData.disease || '',
        sex: initialData.sex as 'MALE' | 'FEMALE' | 'OTHER',
        admissionStatus: validAdmissionStatus,
        age: initialData.age,
      });
    } else {
      reset({
        patientId: '',
        name: '',
        disease: '',
        sex: 'MALE',
        admissionStatus: 'REGISTERED',
        age: 0,
      });
    }
  }, [initialData, reset]);

  const onSubmit = async (data: PatientFormData) => {
    try {
      if (isEditing && initialData) {
        await updateMutation.mutateAsync({ id: initialData.id, patient: data });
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
      title={isEditing ? 'Edit Patient' : 'Add Patient'}
      size="md"
    >
      <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          <Input
            label="Patient ID"
            {...register('patientId')}
            error={errors.patientId?.message}
            placeholder="e.g., PAT001"
          />
          <Input
            label="Name"
            {...register('name')}
            error={errors.name?.message}
            placeholder="Patient name"
          />
        </div>

        <Input
          label="Disease"
          {...register('disease')}
          error={errors.disease?.message}
          placeholder="Diagnosis or disease"
        />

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

          <div>
            <label className="block text-sm font-medium text-slate-700 mb-1">Admission Status</label>
            <select
              {...register('admissionStatus')}
              className="w-full px-3 py-2.5 rounded-xl border border-slate-300 bg-white text-slate-900 focus:ring-2 focus:ring-primary-500"
            >
              <option value="REGISTERED">Registered</option>
              <option value="ADMITTED">Admitted</option>
              <option value="DISCHARGED">Discharged</option>
              <option value="OUTPATIENT">Outpatient</option>
              <option value="EMERGENCY">Emergency</option>
            </select>
          </div>
        </div>

        <Input
          label="Age"
          type="number"
          {...register('age', { valueAsNumber: true })}
          error={errors.age?.message}
          placeholder="Patient age"
        />

        <div className="flex justify-end gap-3 pt-4">
          <Button type="button" variant="outline" onClick={onClose}>
            Cancel
          </Button>
          <Button type="submit" loading={isSubmitting || createMutation.isPending || updateMutation.isPending}>
            <Save className="w-4 h-4 mr-2" />
            {isEditing ? 'Update Patient' : 'Create Patient'}
          </Button>
        </div>
      </form>
    </Modal>
  );
};

export default PatientFormModal;