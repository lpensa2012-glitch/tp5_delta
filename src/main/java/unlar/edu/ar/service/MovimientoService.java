package unlar.edu.ar.service;

import java.util.List;

import unlar.edu.ar.dto.MovimientoRequest;
import unlar.edu.ar.dto.Response.MovimientoResponse;

public interface MovimientoService {

    MovimientoResponse registrarMovimiento(MovimientoRequest request);

    List<MovimientoResponse> historialProducto(Long productoId);

}