package com.example.hospitalManagementSystem.service.impl;

import com.example.hospitalManagementSystem.entity.Patient;
import com.example.hospitalManagementSystem.repository.PatientRepository;
import com.example.hospitalManagementSystem.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    @Override
    public Patient getpatientbyid(Long id) {
        return patientRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}
