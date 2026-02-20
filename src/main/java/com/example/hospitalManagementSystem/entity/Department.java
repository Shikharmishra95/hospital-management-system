package com.example.hospitalManagementSystem.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity

public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length =100 )
    private String name;

    @OneToOne
    private Doctor headDoctor;


    @ManyToMany
    @JoinTable(name = "my_dpt_column",
    joinColumns =@JoinColumn (name = "dpt_id"),
    inverseJoinColumns = @JoinColumn(name = "doctor_id"))
    private Set<Doctor> doctors= new HashSet<>();
}
