package com.edufuturo.matricula.controller;

import com.edufuturo.matricula.dto.AcademicLoadRequestDTO;
import com.edufuturo.matricula.entity.AcademicLoad;
import com.edufuturo.matricula.service.AcademicLoadService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/academic-loads")
@CrossOrigin(origins = "*")
@Tag(name = "3. Carga Horaria", description = "Endpoints para la asignación de docentes a cursos de carreras profesionales")
public class AcademicLoadController {

    @Autowired
    private AcademicLoadService academicLoadService;

    // US-03: Listar carga horaria por periodo
    @GetMapping
    @Operation(summary = "Consultar Carga Horaria", description = "Retorna la programación y asignación docente para un período académico determinado.")
    public List<AcademicLoad> getAcademicLoadByPeriod(@RequestParam(value = "period", defaultValue = "2026-I") String period) {
        return academicLoadService.getAcademicLoadByPeriod(period);
    }

    // US-03: Asignar docente (Carga Horaria)
    @PostMapping
    @Operation(summary = "Asignar Docente", description = "Crea o actualiza la asignación de un docente para un curso y carrera en un período específico.")
    public ResponseEntity<AcademicLoad> assignTeacher(@RequestBody AcademicLoadRequestDTO dto) {
        AcademicLoad load = academicLoadService.assignTeacher(dto);
        return ResponseEntity.ok(load);
    }
}
