package unlar.edu.ar.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import unlar.edu.ar.service.PerformanceReportService;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PerformanceReportService performanceReportService;

    @GetMapping("/performance")
    public Map<String, Object> reporte() {
        return performanceReportService.generarReporte();
    }
}