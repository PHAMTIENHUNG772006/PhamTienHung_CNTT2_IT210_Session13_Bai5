package com.re.session13_bai5.repository;

import com.re.session13_bai5.model.Patient;

import java.util.List;

public interface PatientRepository {
    List<Patient> findAll();
}
