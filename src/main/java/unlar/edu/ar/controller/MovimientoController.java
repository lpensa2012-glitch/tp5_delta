package unlar.edu.ar.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import unlar.edu.ar.dto.request.MovimientoRequest;
import unlar.edu.ar.dto.response.MovimientoResponse;
import unlar.edu.ar.service.MovimientoService;

@RestController
@RequestMapping("/movimientos")
@RequiredArgsConstructor
public class MovimientoController {

    private final MovimientoService movimientoService;

    @PostMapping
    public MovimientoResponse registrar(@RequestBody MovimientoRequest request) {
        return movimientoService.registrarMovimiento(request);
    }

    @GetMapping("/producto/{id}")
    public List<MovimientoResponse> historial(@PathVariable Long id) {
        return movimientoService.historialProducto(id);
    }
}