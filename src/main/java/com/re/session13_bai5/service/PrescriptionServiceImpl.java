package com.re.session13_bai5.service;

import com.re.session13_bai5.model.Prescription;
import com.re.session13_bai5.repository.PrescriptionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService {

    @Autowired
    private PrescriptionRepository repository;

    @Override
    public List<Prescription> getAll() {
        return repository.findAll();
    }

    @Override
    public void save(Prescription prescription) {
        repository.save(prescription);
    }


    @Override
    public List<Prescription> search(String code) {
        return repository.findByPatientCode(code);
    }
}
