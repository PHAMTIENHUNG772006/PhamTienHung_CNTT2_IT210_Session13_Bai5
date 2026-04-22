package com.re.session13_bai5.repository;

import com.re.session13_bai5.model.Prescription;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class PrescriptionRepositoryImpl implements PrescriptionRepository {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Prescription> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Prescription", Prescription.class)
                .list();
    }

    @Override
    public void save(Prescription prescription) {
        Session session = sessionFactory.openSession();

        try {
            session.persist(prescription);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public List<Prescription> findByPatientCode(String code) {
        return sessionFactory.getCurrentSession()
                .createQuery("from Prescription p where p.patient.code = :code", Prescription.class)
                .setParameter("code", code)
                .list();
    }
}