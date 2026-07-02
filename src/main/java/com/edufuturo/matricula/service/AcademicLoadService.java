package com.edufuturo.matricula.service;

import com.edufuturo.matricula.dto.AcademicLoadRequestDTO;
import com.edufuturo.matricula.entity.AcademicLoad;
import com.edufuturo.matricula.entity.AcademicLoadId;
import com.edufuturo.matricula.entity.Career;
import com.edufuturo.matricula.entity.Course;
import com.edufuturo.matricula.entity.Teacher;
import com.edufuturo.matricula.exception.MatriculaException;
import com.edufuturo.matricula.repository.AcademicLoadRepository;
import com.edufuturo.matricula.repository.CareerRepository;
import com.edufuturo.matricula.repository.CourseRepository;
import com.edufuturo.matricula.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AcademicLoadService {

    @Autowired
    private AcademicLoadRepository academicLoadRepository;

    @Autowired
    private CareerRepository careerRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    // US-03: Listar carga horaria por periodo
    public List<AcademicLoad> getAcademicLoadByPeriod(String period) {
        return academicLoadRepository.findByIdPeriod(period);
    }

    // US-03: Asignar docente (Carga Horaria)
    @Transactional
    public AcademicLoad assignTeacher(AcademicLoadRequestDTO dto) {
        Career career = careerRepository.findById(dto.getCareerId())
                .orElseThrow(() -> new MatriculaException("La carrera especificada no existe."));
        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new MatriculaException("El curso especificado no existe."));
        Teacher teacher = teacherRepository.findById(dto.getTeacherId())
                .orElseThrow(() -> new MatriculaException("El docente especificado no existe."));

        // Clave compuesta (career_id, course_id, period)
        AcademicLoadId loadId = new AcademicLoadId(career.getCareerId(), course.getCourseId(), dto.getPeriod());
        
        // Creamos o actualizamos la asignación
        AcademicLoad academicLoad = new AcademicLoad(loadId, career, course, teacher);
        return academicLoadRepository.save(academicLoad);
    }
}
