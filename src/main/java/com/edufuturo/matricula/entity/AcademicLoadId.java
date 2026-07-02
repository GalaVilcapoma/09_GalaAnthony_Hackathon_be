package com.edufuturo.matricula.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class AcademicLoadId implements Serializable {

    @Column(name = "career_id", length = 10)
    private String careerId;

    @Column(name = "course_id", length = 10)
    private String courseId;

    @Column(name = "period", length = 10)
    private String period;

    // Constructors
    public AcademicLoadId() {}

    public AcademicLoadId(String careerId, String courseId, String period) {
        this.careerId = careerId;
        this.courseId = courseId;
        this.period = period;
    }

    // Getters and Setters
    public String getCareerId() {
        return careerId;
    }

    public void setCareerId(String careerId) {
        this.careerId = careerId;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AcademicLoadId that = (AcademicLoadId) o;
        return Objects.equals(careerId, that.careerId) &&
               Objects.equals(courseId, that.courseId) &&
               Objects.equals(period, that.period);
    }

    @Override
    public int hashCode() {
        return Objects.hash(careerId, courseId, period);
    }
}
