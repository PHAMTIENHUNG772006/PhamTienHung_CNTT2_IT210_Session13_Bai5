package com.re.session13_bai5.service;

import com.re.session13_bai5.model.Prescription;

import java.util.List;

public interface PrescriptionService {
    List<Prescription> getAll();
    void save(Prescription prescription);
    List<Prescription> search(String code);
}
