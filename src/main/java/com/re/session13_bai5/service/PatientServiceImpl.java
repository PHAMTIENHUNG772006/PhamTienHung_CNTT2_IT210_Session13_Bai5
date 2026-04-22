package com.re.session13_bai5.service;

import com.re.session13_bai5.model.Patient;
import com.re.session13_bai5.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {

    @Autowired
    private PatientRepository repository;

    @Override
    public List<Patient> getAll() {
        return repository.findAll();
    }
}