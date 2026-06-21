package unlar.edu.ar.service;

import java.util.List;
import unlar.edu.ar.dto.MovimientoRequest;
import unlar.edu.ar.dto.Response.MovimientoResponse;
import org.springframework.boot.autoconfigure.security.reactive.PathRequest;
import unlar.edu.ar.dto.ProductoRequest;
import unlar.edu.ar.model.Producto;

@SuppressWarnings("unused")
public interface ProductoService {

    List<unlar.edu.ar.dto.ProductoRequest> listar();

    unlar.edu.ar.dto.ProductoRequest buscarPorId(Long id);

    Producto crear(PathRequest request);

    Producto actualizar(Long id, PathRequest request);

    void eliminar(Long id);

    List<Producto> buscarPorNombre(String nombre);

}