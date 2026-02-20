package com.example.hospitalManagementSystem.service;

import com.example.hospitalManagementSystem.entity.Insurance;

import java.util.List;

public interface InsuranceService {

    Insurance saveInsurance(Insurance insurance);

    Insurance getInsuranceById(Long id);

    List<Insurance> getAllInsurance();

    void deleteInsurance(Long id);
}
