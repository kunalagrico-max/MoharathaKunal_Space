package com.Kunal.s.project.hospital.management.service;

import com.Kunal.s.project.hospital.management.entity.Appointment;
import com.Kunal.s.project.hospital.management.entity.Doctor;
import com.Kunal.s.project.hospital.management.entity.Patient;
import com.Kunal.s.project.hospital.management.repository.AppointmentRepository;
import com.Kunal.s.project.hospital.management.repository.DoctorRepository;
import com.Kunal.s.project.hospital.management.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public Appointment createNewAppointment(Appointment appointment,long doctorId, int patientId)
    {
        Doctor doctor=doctorRepository.findById(doctorId).orElseThrow();
        Patient patient= patientRepository.findById(patientId).orElseThrow();

        if(appointment.getId()!=null) throw new IllegalArgumentException("Appointment should not have id");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment);
        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment reassignAppointmentToAnotherDoctor(Long AppointmentId, Long DoctorID)
    {
        Appointment appointment=appointmentRepository.findById(AppointmentId).orElseThrow();
        Doctor doctor= doctorRepository.findById(DoctorID).orElseThrow();
        appointment.setDoctor(doctor);
        doctor.getAppointments().add(appointment);
        return appointment;
    }


}
