package com.edufuturo.matricula.repository;

import com.edufuturo.matricula.dto.CommissionDTO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DashboardRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @SuppressWarnings("unchecked")
    public List<CommissionDTO> getCommissionDashboard() {
        String sql = "SELECT PromoterDNI, PromoterName, CampusName, TotalActiveEnrollments, TotalSalesAmount, EstimatedCommissions FROM V_Commission_Dashboard";
        Query query = entityManager.createNativeQuery(sql);
        List<Object[]> results = query.getResultList();
        List<CommissionDTO> list = new ArrayList<>();
        
        for (Object[] row : results) {
            String promoterDni = (String) row[0];
            String promoterName = (String) row[1];
            String campusName = (String) row[2];
            
            Number countNum = (Number) row[3];
            Long totalActiveEnrollments = countNum != null ? countNum.longValue() : 0L;
            
            BigDecimal totalSales = (BigDecimal) row[4];
            BigDecimal totalSalesAmount = totalSales != null ? totalSales : BigDecimal.ZERO;
            
            BigDecimal estComms = (BigDecimal) row[5];
            BigDecimal estimatedCommissions = estComms != null ? estComms : BigDecimal.ZERO;
            
            list.add(new CommissionDTO(promoterDni, promoterName, campusName, totalActiveEnrollments, totalSalesAmount, estimatedCommissions));
        }
        return list;
    }
}
