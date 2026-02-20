package com.example.hospitalManagementSystem;

import com.example.hospitalManagementSystem.dto.BGCountDto;
import com.example.hospitalManagementSystem.entity.Patient;
import com.example.hospitalManagementSystem.repository.PatientRepository;
import com.example.hospitalManagementSystem.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;


import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientService patientService;

    @Autowired
    private PatientRepository patientRepository;


    @Test
    public void testFindById() {

        Patient patient = patientRepository.findById(1L)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        System.out.println(patient);
    }


    @Test
    public void testCountBloodGroup() {

//        List<Object[]> bglist = patientRepository.countEachBloodGroupType();
        List<BGCountDto>bglist = patientRepository.countEachBloodGroupType();

        for (BGCountDto response : bglist) {
//            System.out.println("Blood Group: " + objects[0] +
//                    " Count: " + objects[1]);
            System.out.println(response);
        }
    }


    @Test
    public void testFindAll() {

        List<Patient> patients = patientRepository.findAll();

        System.out.println(patients);
    }


    @Test
    public void testFindByDobOrGmail() {

        List<Patient> patientsList =
                patientRepository.findByDobOrGmail(
                        LocalDate.of(2005, 7, 22),
                        "@gmail.com"
                );

        for (Patient patient : patientsList) {
            System.out.println(patient);
        }
    }


    @Test
    public void testFindByBloodGroup() {

        List<Patient> patientsList =
                patientRepository.findByBloodGroup("A+");

        for (Patient patient : patientsList) {
            System.out.println(patient);
        }
    }


    @Test
    public void testFindAllPatientsNative() {

        Page<Patient> patientsList =
                patientRepository.findAllPatients(PageRequest.of(0,2, Sort.by("name")));

        for (Patient patient : patientsList) {
            System.out.println(patient);
        }
    }
}
