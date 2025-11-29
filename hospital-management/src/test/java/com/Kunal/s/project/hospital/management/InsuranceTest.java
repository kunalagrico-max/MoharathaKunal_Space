package com.Kunal.s.project.hospital.management;

import com.Kunal.s.project.hospital.management.entity.Appointment;
import com.Kunal.s.project.hospital.management.entity.Insurance;
import com.Kunal.s.project.hospital.management.entity.Patient;
import com.Kunal.s.project.hospital.management.service.AppointmentService;
import com.Kunal.s.project.hospital.management.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testInsurance()
    {
        Insurance insurance=Insurance.builder()
                .policyNumber("HDFC1234")
                .provider("HDFC")
                .validUntil(LocalDate.of(2020,2,6 ))
                .build();

        Patient patient=insuranceService.assignInsuranceToPatient(insurance,1);
        System.out.println(patient);

        insuranceService.removeInsuaranceFromPatient(1);
    }

    @Test
    public void testAppointmentCreation()
    {
        Appointment appointment= Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,11,1,14,00))
                .reason("Cancer")
                .build();

        var newAppointment=appointmentService.createNewAppointment(appointment,1,4);

        var updatedAppointment=appointmentService.reassignAppointmentToAnotherDoctor(newAppointment.getId(), 3L);
    }
}
