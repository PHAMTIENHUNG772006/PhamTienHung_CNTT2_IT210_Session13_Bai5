package com.re.session13_bai5.service;

import com.re.session13_bai5.model.Medicine;
import com.re.session13_bai5.repository.MedicineRepository;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MedicineServiceImpl implements MedicineService {

    @Autowired
    private MedicineRepository repository;

    @Override
    public List<Medicine> getAll() {
        return repository.findAll();
    }
}