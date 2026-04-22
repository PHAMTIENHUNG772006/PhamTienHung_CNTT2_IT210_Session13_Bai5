package com.re.session13_bai5.repository;

import com.re.session13_bai5.model.Patient;
import jakarta.transaction.Transactional;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Transactional
public class PatientRepositoryImpl implements PatientRepository {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Patient> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Patient", Patient.class)
                .list();
    }
}
