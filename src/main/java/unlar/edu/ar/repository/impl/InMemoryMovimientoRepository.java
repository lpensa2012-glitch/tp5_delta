package unlar.edu.ar.repository.impl;

import java.util.List;
import java.util.stream.Collectors;

import unlar.edu.ar.model.MovimientoInventario;
import unlar.edu.ar.repository.GenericInMemoryRepository;
import unlar.edu.ar.repository.MovimientoRepository;

public class InMemoryMovimientoRepository
        extends GenericInMemoryRepository<MovimientoInventario>
        implements MovimientoRepository {

    @Override
    public MovimientoInventario save(MovimientoInventario movimiento) {

        if (movimiento.getId() == null) {
            movimiento.setId(idGenerator.getAndIncrement());
        }

        dataStore.put(movimiento.getId(), movimiento);

        return movimiento;
    }

    @Override
    public List<MovimientoInventario> buscarPorProducto(Long productoId) {

        return dataStore.values()
                .stream()
                .filter(m -> m.getProducto().getId().equals(productoId))
                .collect(Collectors.toList());
    }

}