package com.edufuturo.matricula.controller;

import com.edufuturo.matricula.dto.EnrollmentRequestDTO;
import com.edufuturo.matricula.entity.Enrollment;
import com.edufuturo.matricula.service.EnrollmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@CrossOrigin(origins = "*")
@Tag(name = "2. Matrículas", description = "Endpoints para registrar, consultar y anular matrículas de alumnos")
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    // US-02: Obtener todas las matrículas activas
    @GetMapping
    @Operation(summary = "Listar Matrículas Activas", description = "Retorna el listado de todas las matrículas vigentes ordenadas de manera descendente por fecha de registro.")
    public List<Enrollment> getActiveEnrollments() {
        return enrollmentService.getActiveEnrollments();
    }

    // US-01: Registrar una nueva matrícula
    @PostMapping
    @Operation(summary = "Registrar Matrícula", description = "Registra una nueva matrícula en el sistema, validando que el alumno no tenga matrículas duplicadas en la misma carrera y período.")
    public ResponseEntity<Enrollment> registerEnrollment(@RequestBody EnrollmentRequestDTO dto) {
        Enrollment enrollment = enrollmentService.createEnrollment(dto);
        return ResponseEntity.ok(enrollment);
    }

    // US-02: Borrado Lógico (Soft Delete / Anular Matrícula)
    @PutMapping("/{id}/cancel")
    @Operation(summary = "Anular Matrícula", description = "Realiza una anulación lógica (soft delete) de la matrícula cambiando su estado mediante la fecha de eliminación.")
    public ResponseEntity<Enrollment> cancelEnrollment(@PathVariable("id") String enrollmentId) {
        Enrollment enrollment = enrollmentService.cancelEnrollment(enrollmentId);
        return ResponseEntity.ok(enrollment);
    }
}
