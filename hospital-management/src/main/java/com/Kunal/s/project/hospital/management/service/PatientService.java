package com.Kunal.s.project.hospital.management.service;

import com.Kunal.s.project.hospital.management.entity.Patient;
import com.Kunal.s.project.hospital.management.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public Patient getPatientById(int id)
    {
        Patient p1=patientRepository.findById(id).orElseThrow();
        Patient p2=patientRepository.findById(id).orElseThrow();
        System.out.println(p1==p2);
        p1.setName("Anya");
        p1.setEmail("Anya@mail");
        p1.setGender("female");
        return p1;
    }
}
