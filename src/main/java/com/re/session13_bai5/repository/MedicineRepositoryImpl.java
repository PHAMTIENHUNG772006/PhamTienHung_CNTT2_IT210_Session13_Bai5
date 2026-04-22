package com.re.session13_bai5.repository;

import com.re.session13_bai5.model.Medicine;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class MedicineRepositoryImpl implements MedicineRepository {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public List<Medicine> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Medicine", Medicine.class)
                .list();
    }
}