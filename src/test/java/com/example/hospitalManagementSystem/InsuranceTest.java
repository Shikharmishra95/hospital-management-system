package com.example.hospitalManagementSystem;

import com.example.hospitalManagementSystem.entity.Appointment;
import com.example.hospitalManagementSystem.entity.Insurance;
import com.example.hospitalManagementSystem.entity.Patient;
import com.example.hospitalManagementSystem.repository.AppointmentRepository;
import com.example.hospitalManagementSystem.repository.DoctorRepository;
import com.example.hospitalManagementSystem.repository.PatientRepository;
import com.example.hospitalManagementSystem.service.AppointmentService;
import com.example.hospitalManagementSystem.service.InsuranceService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    DoctorRepository doctorRepository;

    @Autowired
    PatientRepository patientRepository;


    @Test
    public void createAppointment() {
        Appointment appointment = Appointment.builder()
                .appointmentDate(LocalDate.of(2025,2,12))
                .reason("Fever")
                .build();

        var NewAppointment=appointmentService.createAppointment(appointment,1L,2L);
        System.out.println(NewAppointment);

        var updateAppointment= appointmentService.updateAppointment(NewAppointment.getId(),2L);
        System.out.println(updateAppointment);

    }



//
//    @Test
//    public void assignInsurance(){
//        Insurance insurance = Insurance.builder()
//                .policyNumber("HDF1525")
//                .validUntil(LocalDate.parse("2031-12-31"))
//
//                        .provider("HDFC")
//                .build();
//
//        Patient patient= insuranceService.assignInsurance(insurance,2L);  //Persistence Context
//        System.out.println(patient);
//    }

}
