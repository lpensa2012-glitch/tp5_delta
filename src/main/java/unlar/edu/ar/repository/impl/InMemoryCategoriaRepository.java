package unlar.edu.ar.repository.impl;

import unlar.edu.ar.model.Categoria;
import unlar.edu.ar.repository.CategoriaRepository;
import unlar.edu.ar.repository.GenericInMemoryRepository;

public class InMemoryCategoriaRepository
        extends GenericInMemoryRepository<Categoria>
        implements CategoriaRepository {

    @Override
    public Categoria save(Categoria categoria) {

        if (categoria.getId() == null) {
            categoria.setId(idGenerator.getAndIncrement());
        }

        dataStore.put(categoria.getId(), categoria);

        return categoria;
    }

}