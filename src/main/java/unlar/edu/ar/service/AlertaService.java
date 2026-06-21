package unlar.edu.ar.service;

import java.util.List;

import unlar.edu.ar.dto.MovimientoRequest;
import unlar.edu.ar.dto.Response.AlertaStockResponse;
import unlar.edu.ar.dto.Response.MovimientoResponse;

@SuppressWarnings("unused")
public interface AlertaService {

    List<AlertaStockResponse> obtenerAlertas();

}