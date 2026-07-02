package com.edufuturo.matricula.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Promoters")
public class Promoter {

    @Id
    @Column(name = "dni", length = 8)
    private String dni;

    @Column(name = "full_name", nullable = false, length = 150)
    private String fullName;

    @ManyToOne
    @JoinColumn(name = "base_campus_id")
    private Campus baseCampus;

    @Column(name = "corporate_email", nullable = false, length = 100)
    private String corporateEmail;

    // Constructors
    public Promoter() {}

    public Promoter(String dni, String fullName, Campus baseCampus, String corporateEmail) {
        this.dni = dni;
        this.fullName = fullName;
        this.baseCampus = baseCampus;
        this.corporateEmail = corporateEmail;
    }

    // Getters and Setters
    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Campus getBaseCampus() {
        return baseCampus;
    }

    public void setBaseCampus(Campus baseCampus) {
        this.baseCampus = baseCampus;
    }

    public String getCorporateEmail() {
        return corporateEmail;
    }

    public void setCorporateEmail(String corporateEmail) {
        this.corporateEmail = corporateEmail;
    }
}
