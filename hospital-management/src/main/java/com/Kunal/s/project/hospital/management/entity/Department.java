package com.Kunal.s.project.hospital.management.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false,length = 100,unique = true)
    private String name;

    @OneToOne
    private Doctor headDoctor;

    @ManyToMany
    @JoinTable(name = "my_department_doctors",joinColumns = @JoinColumn(name="dpt_id"),inverseJoinColumns = @JoinColumn(name = "doctor_id"))
    private Set<Doctor> doctors= new HashSet<>();


}
