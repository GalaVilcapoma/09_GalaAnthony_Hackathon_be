package com.edufuturo.matricula.dto;

import java.math.BigDecimal;

public class EnrollmentRequestDTO {
    private String studentDni;
    private String studentFirstName;
    private String studentLastName;
    private String studentPersonalEmail;
    private String studentPhone;
    private String careerId;
    private String campusId;
    private String promoterDni;
    private BigDecimal amount;
    private String period;

    // Getters and Setters
    public String getStudentDni() {
        return studentDni;
    }

    public void setStudentDni(String studentDni) {
        this.studentDni = studentDni;
    }

    public String getStudentFirstName() {
        return studentFirstName;
    }

    public void setStudentFirstName(String studentFirstName) {
        this.studentFirstName = studentFirstName;
    }

    public String getStudentLastName() {
        return studentLastName;
    }

    public void setStudentLastName(String studentLastName) {
        this.studentLastName = studentLastName;
    }

    public String getStudentPersonalEmail() {
        return studentPersonalEmail;
    }

    public void setStudentPersonalEmail(String studentPersonalEmail) {
        this.studentPersonalEmail = studentPersonalEmail;
    }

    public String getStudentPhone() {
        return studentPhone;
    }

    public void setStudentPhone(String studentPhone) {
        this.studentPhone = studentPhone;
    }

    public String getCareerId() {
        return careerId;
    }

    public void setCareerId(String careerId) {
        this.careerId = careerId;
    }

    public String getCampusId() {
        return campusId;
    }

    public void setCampusId(String campusId) {
        this.campusId = campusId;
    }

    public String getPromoterDni() {
        return promoterDni;
    }

    public void setPromoterDni(String promoterDni) {
        this.promoterDni = promoterDni;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getPeriod() {
        return period;
    }

    public void setPeriod(String period) {
        this.period = period;
    }
}
