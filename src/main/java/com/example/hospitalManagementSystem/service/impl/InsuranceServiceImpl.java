package com.example.hospitalManagementSystem.service.impl;

import com.example.hospitalManagementSystem.entity.Insurance;
import com.example.hospitalManagementSystem.repository.InsuranceRepository;
import com.example.hospitalManagementSystem.service.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InsuranceServiceImpl implements InsuranceService {

    private final InsuranceRepository insuranceRepository;

    @Override
    public Insurance saveInsurance(Insurance insurance) {
        return insuranceRepository.save(insurance);
    }

    @Override
    public Insurance getInsuranceById(Long id) {
        return insuranceRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Insurance> getAllInsurance() {
        return insuranceRepository.findAll();
    }

    @Override
    public void deleteInsurance(Long id) {
        insuranceRepository.deleteById(id);
    }
}
