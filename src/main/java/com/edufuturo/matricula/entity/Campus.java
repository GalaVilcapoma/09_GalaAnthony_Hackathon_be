package com.edufuturo.matricula.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Campuses")
public class Campus {

    @Id
    @Column(name = "campus_id", length = 10)
    private String campusId;

    @Column(name = "campus_name", nullable = false, length = 100)
    private String campusName;

    @Column(name = "city", nullable = false, length = 50)
    private String city;

    // Constructors
    public Campus() {}

    public Campus(String campusId, String campusName, String city) {
        this.campusId = campusId;
        this.campusName = campusName;
        this.city = city;
    }

    // Getters and Setters
    public String getCampusId() {
        return campusId;
    }

    public void setCampusId(String campusId) {
        this.campusId = campusId;
    }

    public String getCampusName() {
        return campusName;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
