package unlar.edu.ar.repository;

import java.util.List;

import unlar.edu.ar.model.MovimientoInventario;

public interface MovimientoRepository extends IgenericRepository<MovimientoInventario, Long> {
    
    List<MovimientoInventario> buscarPorProducto(Long productoId);

}