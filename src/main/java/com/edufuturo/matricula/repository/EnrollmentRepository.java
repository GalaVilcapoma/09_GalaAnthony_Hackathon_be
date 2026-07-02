package com.edufuturo.matricula.repository;

import com.edufuturo.matricula.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, String> {
    
    // US-02: Listar matrículas activas (no anuladas)
    List<Enrollment> findByDeletedAtIsNullOrderByRegistrationDateDesc();

    // US-01: Validar si el estudiante ya tiene una matrícula activa en la misma carrera y período
    boolean existsByStudentDniAndCareerCareerIdAndPeriodAndDeletedAtIsNull(String studentDni, String careerId, String period);
}
