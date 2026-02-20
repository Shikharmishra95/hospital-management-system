package com.example.hospitalManagementSystem.service;

import com.example.hospitalManagementSystem.entity.Doctor;

import java.util.List;

public interface DoctorService {

    Doctor saveDoctor(Doctor doctor);

    Doctor getDoctorById(Long id);

    List<Doctor> getAllDoctors();

    void deleteDoctor(Long id);
}
