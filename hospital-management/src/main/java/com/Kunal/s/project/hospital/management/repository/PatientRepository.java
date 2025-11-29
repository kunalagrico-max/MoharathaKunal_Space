package com.Kunal.s.project.hospital.management.repository;

import com.Kunal.s.project.hospital.management.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Integer>
{
  //  Patient findByName(String name);
    List<Patient> findByGender(String gender);
    List<Patient> findByNameAndEmail(String name, String email);
    List<Patient> findByNameContaining(String name);

    @Query("select p from Patient p where p.name='kunal'")
    Patient findByName(@Param("name") String name);

    @Query("select p from Patient p where p.birth_date > :birth_date ")
    List<Patient>  findByBornAfterDate(@Param("birth_date")LocalDateTime birthDate);
//
//    @Query("select p from Patient p where email= :email")
//    List<Patient> findByEmail(@Param("email") String email);
//
//    @Query("select p.gender,Count(p) from Patient p group by p.gender")
//    List<Object[]> findCountByGender();

    @Query(value = "select * from patient", nativeQuery = true)
    List<Patient> findAllPatients();

    @Query(" select p from patient p left join fetch p.appointments")
    List<Patient> findAllPatientWithAppointment();
}
