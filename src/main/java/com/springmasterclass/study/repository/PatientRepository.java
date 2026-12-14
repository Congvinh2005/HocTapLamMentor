package com.springmasterclass.study.repository;

import com.springmasterclass.study.entity.user.Patient;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    @Query("SELECT p FROM Patient p JOIN FETCH p.checkups")
    List<Patient> findAllWitCheckUp();

    @EntityGraph(attributePaths = {"checkups"})
    @Query("SELECT p FROM Patient p")
    List<Patient> findAllWithCheckupsOtimaize();

}

