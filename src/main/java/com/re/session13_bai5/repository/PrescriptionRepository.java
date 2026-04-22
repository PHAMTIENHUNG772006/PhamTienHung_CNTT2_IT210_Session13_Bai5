package com.re.session13_bai5.repository;

import com.re.session13_bai5.model.Prescription;

import java.util.List;

public interface PrescriptionRepository {
    List<Prescription> findAll();
    void save(Prescription prescription);
    List<Prescription> findByPatientCode(String code);
}
