package com.example.hospitalManagementSystem.service;


import com.example.hospitalManagementSystem.entity.Appointment;
import com.example.hospitalManagementSystem.entity.Doctor;
import com.example.hospitalManagementSystem.entity.Patient;
import com.example.hospitalManagementSystem.repository.AppointmentRepository;
import com.example.hospitalManagementSystem.repository.DoctorRepository;
import com.example.hospitalManagementSystem.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    public final AppointmentRepository appointmentRepository;
    public final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;


@Transactional
    public Appointment createAppointment(Appointment appointment,Long doctorId,Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        return appointmentRepository.save(appointment);
    }

    @Transactional
    public Appointment updateAppointment(Long appointmentId, Long doctorId) {
    Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
    Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
    appointment.setDoctor(doctor);
    return appointment;

    }
}
