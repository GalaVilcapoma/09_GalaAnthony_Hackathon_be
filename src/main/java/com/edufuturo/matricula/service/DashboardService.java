package com.edufuturo.matricula.service;

import com.edufuturo.matricula.dto.CommissionDTO;
import com.edufuturo.matricula.repository.DashboardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private DashboardRepository dashboardRepository;

    // US-04: Obtener comisiones del Dashboard
    public List<CommissionDTO> getCommissions() {
        return dashboardRepository.getCommissionDashboard();
    }
}
