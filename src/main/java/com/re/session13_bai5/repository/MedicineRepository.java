package com.re.session13_bai5.repository;

import com.re.session13_bai5.model.Medicine;
import java.util.List;

public interface MedicineRepository {
    List<Medicine> findAll();
}
