package unlar.edu.ar.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import unlar.edu.ar.dto.response.AlertaStockResponse;
import unlar.edu.ar.service.AlertaService;

@RestController
@RequestMapping("/alertas")
@RequiredArgsConstructor
public class AlertaController {

    private final AlertaService alertaService;

    @GetMapping
    public List<AlertaStockResponse> listar() {
        return alertaService.obtenerAlertas();
    }
}