
package com.ejemplo.articulos.service;

import com.ejemplo.articulos.model.Articulo;
import java.util.List;
import java.util.Optional;

// Definimos el contrato  capa de servicios,
// estableciendo las operaciones CRUD  a implementar.

public interface ArticuloService {

    // Obtengo la lista completa de artículos.
    List<Articulo> listarArticulos();

    // Busco un artículo por su identificador.
    Optional<Articulo> obtenerArticuloPorId(Long id);

    // Guardo un nuevo artículo en la base de datos.
    Articulo guardarArticulo(Articulo articulo);

    // Actualizo los datos de un artículo existente.
    Articulo actualizarArticulo(Long id, Articulo articulo);

    // Elimino un artículo mediante su identificador.
    void eliminarArticulo(Long id);
}
