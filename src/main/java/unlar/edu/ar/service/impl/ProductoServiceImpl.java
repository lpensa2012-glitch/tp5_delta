package unlar.edu.ar.service.impl;

import java.util.List;

import org.springframework.boot.autoconfigure.security.reactive.PathRequest;

import unlar.edu.ar.dto.ProductoRequest;
import unlar.edu.ar.model.Producto;
import unlar.edu.ar.service.ProductoService;

public class ProductoServiceImpl implements ProductoService {

    @Override
    public List<ProductoRequest> listar() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listar'");
    }

    @Override
    public ProductoRequest buscarPorId(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorId'");
    }

    @Override
    public Producto crear(PathRequest request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'crear'");
    }

    @Override
    public Producto actualizar(Long id, PathRequest request) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizar'");
    }

    @Override
    public void eliminar(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminar'");
    }

    @Override
    public List<Producto> buscarPorNombre(String nombre) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'buscarPorNombre'");
    }

}