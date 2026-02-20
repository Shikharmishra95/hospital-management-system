package com.example.hospitalManagementSystem.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false,length = 100)
    private String specialty;

    @Column(nullable = false,unique = false)
    private String gmail;

    @OneToMany(mappedBy="doctor")
    private List<Appointment> appointment;

}
