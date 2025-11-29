package com.Kunal.s.project.hospital.management.service;

import com.Kunal.s.project.hospital.management.entity.Insurance;
import com.Kunal.s.project.hospital.management.entity.Patient;
import com.Kunal.s.project.hospital.management.repository.InsuranceRepository;
import com.Kunal.s.project.hospital.management.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, int patientId)
    {
        Patient patient =patientRepository.findById(patientId)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found with the id"+ patientId));
        patient.setInsurance(insurance);
        insurance.setPatient(patient);
        return patient;
    }

    @Transactional
    public Patient removeInsuaranceFromPatient(int patientId)
    {
        Patient patient=patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not found with the id"+ patientId));
        patient.setInsurance(null);
        return patient;
    }
}
