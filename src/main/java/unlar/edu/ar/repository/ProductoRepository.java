package unlar.edu.ar.repository;

import java.util.List;

import unlar.edu.ar.model.Producto;

public interface ProductoRepository extends IgenericRepository<Producto, Long> {

    List<Producto> buscarPorCategoria(Long categoriaId);

    List<Producto> buscarPorNombre(String nombre);

}