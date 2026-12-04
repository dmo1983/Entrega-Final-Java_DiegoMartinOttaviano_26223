
package com.ejemplo.articulos.repository;

import com.ejemplo.articulos.model.Articulo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Definimos la capa de acceso a datos de la aplicación.
// Extendemos JpaRepository para utilizar las operaciones CRUD
// que proporciona Spring Data JPA sin escribir consultas SQL.

@Repository
public interface ArticuloRepository extends JpaRepository<Articulo, Long> {

    // Indico que trabajo con la entidad Articulo
    // y que su clave primaria es de tipo Long.

    // ============== MÉTODOS CRUD HEREDADOS ==============

    // findAll()       -> Obtengo todos los artículos.
    // findById(id)    -> Busco un artículo por su ID.
    // save(articulo)  -> Creo o actualizo un artículo.
    // deleteById(id)  -> Elimino un artículo por su ID.

    // No necesito implementar estos métodos manualmente,
    // ya que Spring Data JPA proporciona su implementación.
}
