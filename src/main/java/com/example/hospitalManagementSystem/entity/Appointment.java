package com.example.hospitalManagementSystem.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Length;

import javax.lang.model.element.Name;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate appointmentDate;

    @Column(length = 50)
    private String reason;

    @ManyToOne
    @JoinColumn(name = "patient_id",nullable = false)//patient is required and not null
    private Patient patient;

    @ManyToOne
    @JoinColumn(nullable = false)
    private Doctor doctor;
}
