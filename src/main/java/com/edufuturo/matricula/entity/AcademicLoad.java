package com.edufuturo.matricula.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "AcademicLoad")
public class AcademicLoad {

    @EmbeddedId
    private AcademicLoadId id;

    @ManyToOne
    @MapsId("careerId")
    @JoinColumn(name = "career_id")
    private Career career;

    @ManyToOne
    @MapsId("courseId")
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    // Constructors
    public AcademicLoad() {}

    public AcademicLoad(AcademicLoadId id, Career career, Course course, Teacher teacher) {
        this.id = id;
        this.career = career;
        this.course = course;
        this.teacher = teacher;
    }

    // Getters and Setters
    public AcademicLoadId getId() {
        return id;
    }

    public void setId(AcademicLoadId id) {
        this.id = id;
    }

    public Career getCareer() {
        return career;
    }

    public void setCareer(Career career) {
        this.career = career;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }
}
