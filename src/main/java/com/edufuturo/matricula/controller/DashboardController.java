package com.edufuturo.matricula.controller;

import com.edufuturo.matricula.dto.CommissionDTO;
import com.edufuturo.matricula.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
@Tag(name = "4. Dashboard de Comisiones", description = "Endpoints para el reporte consolidado de ventas, matrículas y comisiones de los promotores")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // US-04: Dashboard de comisiones
    @GetMapping("/commissions")
    @Operation(summary = "Obtener Reporte de Comisiones", description = "Retorna el consolidado de ventas, matrículas y comisiones estimadas para cada promotor comercial.")
    public List<CommissionDTO> getCommissions() {
        return dashboardService.getCommissions();
    }
}
