package com.edufuturo.matricula.service;

import com.edufuturo.matricula.dto.EnrollmentRequestDTO;
import com.edufuturo.matricula.entity.Campus;
import com.edufuturo.matricula.entity.Career;
import com.edufuturo.matricula.entity.Enrollment;
import com.edufuturo.matricula.entity.Promoter;
import com.edufuturo.matricula.entity.Student;
import com.edufuturo.matricula.exception.MatriculaException;
import com.edufuturo.matricula.repository.CampusRepository;
import com.edufuturo.matricula.repository.CareerRepository;
import com.edufuturo.matricula.repository.EnrollmentRepository;
import com.edufuturo.matricula.repository.PromoterRepository;
import com.edufuturo.matricula.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CareerRepository careerRepository;

    @Autowired
    private CampusRepository campusRepository;

    @Autowired
    private PromoterRepository promoterRepository;

    private final Random random = new Random();

    // US-02: Listar matrículas activas
    public List<Enrollment> getActiveEnrollments() {
        return enrollmentRepository.findByDeletedAtIsNullOrderByRegistrationDateDesc();
    }

    // US-01: Registrar una matrícula
    @Transactional
    public Enrollment createEnrollment(EnrollmentRequestDTO dto) {
        // 1. Validaciones de relaciones
        Career career = careerRepository.findById(dto.getCareerId())
                .orElseThrow(() -> new MatriculaException("La carrera especificada no existe."));
        Campus campus = campusRepository.findById(dto.getCampusId())
                .orElseThrow(() -> new MatriculaException("La sede especificada no existe."));
        Promoter promoter = promoterRepository.findById(dto.getPromoterDni())
                .orElseThrow(() -> new MatriculaException("El promotor especificado no existe."));

        // 2. Comprobar si el alumno existe. Si no, lo creamos; si existe, lo actualizamos.
        Student student = studentRepository.findById(dto.getStudentDni())
                .orElse(new Student());
        student.setDni(dto.getStudentDni());
        student.setFirstName(dto.getStudentFirstName());
        student.setLastName(dto.getStudentLastName());
        student.setPersonalEmail(dto.getStudentPersonalEmail());
        student.setPhone(dto.getStudentPhone());
        student = studentRepository.save(student);

        // 3. Validar duplicados de matrícula activa (US-01: UX_Enrollments_Student_Career_Period logic)
        boolean hasActive = enrollmentRepository.existsByStudentDniAndCareerCareerIdAndPeriodAndDeletedAtIsNull(
                student.getDni(), career.getCareerId(), dto.getPeriod()
        );
        if (hasActive) {
            throw new MatriculaException("El estudiante ya cuenta con una matrícula activa para la carrera " 
                    + career.getCareerName() + " en el período " + dto.getPeriod() + ".");
        }

        // 4. Generar ID único MAT-XXXXX
        String enrollmentId;
        do {
            int num = 10000 + random.nextInt(90000);
            enrollmentId = "MAT-" + num;
        } while (enrollmentRepository.existsById(enrollmentId));

        // 5. Crear y guardar matrícula
        Enrollment enrollment = new Enrollment(enrollmentId, student, career, campus, promoter, dto.getAmount(), dto.getPeriod());
        enrollment.setRegistrationDate(LocalDateTime.now());
        return enrollmentRepository.save(enrollment);
    }

    // US-02: Borrado Lógico (Soft Delete)
    @Transactional
    public Enrollment cancelEnrollment(String enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new MatriculaException("La matrícula con ID " + enrollmentId + " no existe."));
        if (enrollment.getDeletedAt() != null) {
            throw new MatriculaException("La matrícula ya se encuentra anulada.");
        }
        enrollment.setDeletedAt(LocalDateTime.now());
        return enrollmentRepository.save(enrollment);
    }
}
