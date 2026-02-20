package com.example.hospitalManagementSystem.repository;

import com.example.hospitalManagementSystem.dto.BGCountDto;
import com.example.hospitalManagementSystem.entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Patient findByName(String name);

    List<Patient> findByDobOrGmail(LocalDate dob, String gmail);

    List<Patient> findByNameContaining(String name);

    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = :bloodGroup")
    List<Patient> findByBloodGroup(@Param("bloodGroup") String bloodGroup);

    @Query("SELECT p FROM Patient p WHERE p.dob = :Dob")
    List<Patient> findBornAfterDate(@Param("dob") LocalDate dob);

    @Query("SELECT new com.example.hospitalManagementSystem.dto.BGCountDto( p.bloodGroup, COUNT(p)) FROM Patient p GROUP BY p.bloodGroup")
    List<BGCountDto> countEachBloodGroupType();

    @Query(value = "SELECT * FROM patient", nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);

    @Modifying
    @Transactional
    @Query("UPDATE Patient p SET p.name = :name WHERE p.id = :id")
    void updateNameWithId(@Param("idd") long id,@Param("nam") String name);
}



