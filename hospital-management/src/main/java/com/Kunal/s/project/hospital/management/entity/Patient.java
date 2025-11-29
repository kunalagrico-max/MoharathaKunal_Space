package com.Kunal.s.project.hospital.management.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@ToString
@Entity
@Data
//@Table(name = "Patient_table")
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    //@Column(name = "Patient_Name")
    private String name;

    private LocalDateTime birth_date;

    //@ToString.Exclude
    private String gender;

    @Column(unique = true)
    private String email;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToOne(cascade = {CascadeType.ALL},orphanRemoval = true)
    @JoinColumn(name ="patient_insurance_id" )  //owning side
    private Insurance insurance;

    @OneToMany(mappedBy = "patient" ,cascade = CascadeType.REMOVE,orphanRemoval = true,fetch = FetchType.EAGER)
    //@ToString.Exclude
    private List<Appointment> appointments= new ArrayList<>();
//    @Enumerated
//    private BloodGroupType bloodGroup;

//    @Override
//    public String toString() {
//        return "Patient{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", birth_date=" + birth_date +
//                ", gender='" + gender + '\'' +
//                ", email='" + email + '\'' +
//                '}';
    }

