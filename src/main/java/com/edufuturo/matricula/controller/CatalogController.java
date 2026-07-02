package com.edufuturo.matricula.controller;

import com.edufuturo.matricula.entity.Campus;
import com.edufuturo.matricula.entity.Career;
import com.edufuturo.matricula.entity.Course;
import com.edufuturo.matricula.entity.Promoter;
import com.edufuturo.matricula.entity.Teacher;
import com.edufuturo.matricula.repository.CampusRepository;
import com.edufuturo.matricula.repository.CareerRepository;
import com.edufuturo.matricula.repository.CourseRepository;
import com.edufuturo.matricula.repository.PromoterRepository;
import com.edufuturo.matricula.repository.TeacherRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
@Tag(name = "5. Catálogos Maestros", description = "Endpoints para la consulta de información de configuración de negocio (sedes, carreras, cursos, docentes, promotores)")
public class CatalogController {

    @Autowired
    private CampusRepository campusRepository;

    @Autowired
    private CareerRepository careerRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private PromoterRepository promoterRepository;

    @Autowired
    private CourseRepository courseRepository;

    @GetMapping("/campuses")
    @Operation(summary = "Listar Sedes/Campuses", description = "Retorna el catálogo completo de las sedes disponibles de la institución.")
    public List<Campus> getCampuses() {
        return campusRepository.findAll();
    }

    @GetMapping("/careers")
    @Operation(summary = "Listar Carreras", description = "Retorna la lista de carreras vigentes, su duración y costo de inversión.")
    public List<Career> getCareers() {
        return careerRepository.findAll();
    }

    @GetMapping("/teachers")
    @Operation(summary = "Listar Docentes", description = "Retorna el listado de docentes registrados en el sistema.")
    public List<Teacher> getTeachers() {
        return teacherRepository.findAll();
    }

    @GetMapping("/promoters")
    @Operation(summary = "Listar Promotores", description = "Retorna la lista de promotores comerciales asignados a las sedes.")
    public List<Promoter> getPromoters() {
        return promoterRepository.findAll();
    }

    @GetMapping("/courses")
    @Operation(summary = "Listar Cursos", description = "Retorna el catálogo completo de asignaturas con sus respectivos créditos.")
    public List<Course> getCourses() {
        return courseRepository.findAll();
    }
}
