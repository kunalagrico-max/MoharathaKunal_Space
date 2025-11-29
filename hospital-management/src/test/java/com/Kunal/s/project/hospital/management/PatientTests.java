package com.Kunal.s.project.hospital.management;

import com.Kunal.s.project.hospital.management.entity.Patient;
import com.Kunal.s.project.hospital.management.repository.PatientRepository;
import com.Kunal.s.project.hospital.management.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository()
    {
        List<Patient> patientList= patientRepository.findAll();
        System.out.println(patientList);

        List<Patient> patientList1=patientRepository.findAllPatientWithAppointment();
        System.out.println(patientList1);
    }

    @Test
    public void testTransactionMethods()
    {
//
//        Patient patient1 =patientRepository.findByName("kunal");
//       List<Patient>  patient2= patientRepository.findByGender("male");
//        System.out.println(patient1);
//        System.out.println(patient2);
        List<Patient> patients=patientRepository.findAll();
        System.out.println(patients);
        List<Patient> patientList= patientRepository.findAllPatients();
        System.out.println(patientList);
//        //Patient patient4= patientRepository.findByBornAfterDate(LocalDate.of(1001,6,5).atStartOfDay());
        //Patient patient3= patientRepository.findByNameOrEmail("kunal","kunal@mail");
//        List<Patient> patientList=patientRepository.findByBornAfterDate(LocalDate.of(2001,6,5).atStartOfDay());
//        for(Patient pl: patientList)
//        {
//            System.out.println(pl);
//        }
//        List<Patient> patientList1= patientRepository.findByEmail("kunal123@mail");
//        for(Patient pl: patientList1)
//        {
//            System.out.println(pl);
//        }
//        List<Patient> patientList=patientRepository.findByName("kunal");
//        for(Patient pl: patientList)
//        {
//            System.out.println(pl);
//        }
//        System.out.println(patient2);
//        List<Object[]> patientList= patientRepository.findCountByGender();
//        for(Object[] pl: patientList)
//        {
//            System.out.println(pl[0]+" "+pl[1]);
//        }

       //System.out.println(patient4);
       // System.out.println(patient3);
    }
}
