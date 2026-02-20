package com.example.hospitalManagementSystem.service;

import com.example.hospitalManagementSystem.entity.Patient;

import java.util.List;

public interface PatientService {

    Patient savePatient(Patient patient);

    Patient getpatientbyid(Long id);

    List<Patient> getAllPatients();

    void deletePatient(Long id);
}
