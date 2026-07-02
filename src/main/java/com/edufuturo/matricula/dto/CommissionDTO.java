package com.edufuturo.matricula.dto;

import java.math.BigDecimal;

public class CommissionDTO {
    private String promoterDni;
    private String promoterName;
    private String campusName;
    private Long totalActiveEnrollments;
    private BigDecimal totalSalesAmount;
    private BigDecimal estimatedCommissions;

    public CommissionDTO() {}

    public CommissionDTO(String promoterDni, String promoterName, String campusName, 
                         Long totalActiveEnrollments, BigDecimal totalSalesAmount, BigDecimal estimatedCommissions) {
        this.promoterDni = promoterDni;
        this.promoterName = promoterName;
        this.campusName = campusName;
        this.totalActiveEnrollments = totalActiveEnrollments;
        this.totalSalesAmount = totalSalesAmount;
        this.estimatedCommissions = estimatedCommissions;
    }

    // Getters and Setters
    public String getPromoterDni() {
        return promoterDni;
    }

    public void setPromoterDni(String promoterDni) {
        this.promoterDni = promoterDni;
    }

    public String getPromoterName() {
        return promoterName;
    }

    public void setPromoterName(String promoterName) {
        this.promoterName = promoterName;
    }

    public String getCampusName() {
        return campusName;
    }

    public void setCampusName(String campusName) {
        this.campusName = campusName;
    }

    public Long getTotalActiveEnrollments() {
        return totalActiveEnrollments;
    }

    public void setTotalActiveEnrollments(Long totalActiveEnrollments) {
        this.totalActiveEnrollments = totalActiveEnrollments;
    }

    public BigDecimal getTotalSalesAmount() {
        return totalSalesAmount;
    }

    public void setTotalSalesAmount(BigDecimal totalSalesAmount) {
        this.totalSalesAmount = totalSalesAmount;
    }

    public BigDecimal getEstimatedCommissions() {
        return estimatedCommissions;
    }

    public void setEstimatedCommissions(BigDecimal estimatedCommissions) {
        this.estimatedCommissions = estimatedCommissions;
    }
}
