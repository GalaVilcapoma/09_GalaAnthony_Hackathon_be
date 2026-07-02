package com.edufuturo.matricula.repository;

import com.edufuturo.matricula.entity.AcademicLoad;
import com.edufuturo.matricula.entity.AcademicLoadId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AcademicLoadRepository extends JpaRepository<AcademicLoad, AcademicLoadId> {
    
    // Listar carga académica de un período
    List<AcademicLoad> findByIdPeriod(String period);
}
