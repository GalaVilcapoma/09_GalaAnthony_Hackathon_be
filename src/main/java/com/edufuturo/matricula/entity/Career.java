package com.edufuturo.matricula.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "Careers")
public class Career {

    @Id
    @Column(name = "career_id", length = 10)
    private String careerId;

    @Column(name = "career_name", nullable = false, length = 100)
    private String careerName;

    @Column(name = "duration_cycles", nullable = false)
    private Integer durationCycles;

    @Column(name = "investment", nullable = false, precision = 10, scale = 2)
    private BigDecimal investment;

    // Constructors
    public Career() {}

    public Career(String careerId, String careerName, Integer durationCycles, BigDecimal investment) {
        this.careerId = careerId;
        this.careerName = careerName;
        this.durationCycles = durationCycles;
        this.investment = investment;
    }

    // Getters and Setters
    public String getCareerId() {
        return careerId;
    }

    public void setCareerId(String careerId) {
        this.careerId = careerId;
    }

    public String getCareerName() {
        return careerName;
    }

    public void setCareerName(String careerName) {
        this.careerName = careerName;
    }

    public Integer getDurationCycles() {
        return durationCycles;
    }

    public void setDurationCycles(Integer durationCycles) {
        this.durationCycles = durationCycles;
    }

    public BigDecimal getInvestment() {
        return investment;
    }

    public void setInvestment(BigDecimal investment) {
        this.investment = investment;
    }
}
