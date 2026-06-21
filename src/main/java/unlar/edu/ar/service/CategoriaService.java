package unlar.edu.ar.service;

import java.util.List;

import unlar.edu.ar.dto.CategoriaRequest;
import unlar.edu.ar.dto.MovimientoRequest;
import unlar.edu.ar.dto.Response.CategoriaResponse;
import unlar.edu.ar.dto.Response.MovimientoResponse;
@SuppressWarnings("unused")
public interface CategoriaService {

    List<CategoriaResponse> listar();

    CategoriaResponse buscarPorId(Long id);

    CategoriaResponse crear(unlar.edu.ar.controller.CategoriaRequest request);

    CategoriaResponse actualizar(Long id, CategoriaRequest request);

    void eliminar(Long id);

}