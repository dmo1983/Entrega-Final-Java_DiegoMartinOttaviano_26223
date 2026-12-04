
package com.ejemplo.articulos.service;

import com.ejemplo.articulos.model.Articulo;
import com.ejemplo.articulos.repository.ArticuloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Identifica esta clase como un servicio de Spring
// e implemento el contrato definido en ArticuloService.
@Service
public class ArticuloServiceImpl implements ArticuloService {

    private final ArticuloRepository articuloRepository;

    // Utilizo la inyección de dependencias por constructor
    // para acceder al repositorio de artículos.
    @Autowired
    public ArticuloServiceImpl(ArticuloRepository articuloRepository) {
        this.articuloRepository = articuloRepository;
    }


    // ==================== LISTAR ====================

    // Recupera todos los artículos disponibles.
    @Override
    public List<Articulo> listarArticulos() {
        return articuloRepository.findAll();
    }


    // ==================== BUSCAR ====================

    // Busca un artículo por su ID utilizando Optional
    // para contemplar la posibilidad de que no exista.
    @Override
    public Optional<Articulo> obtenerArticuloPorId(Long id) {
        return articuloRepository.findById(id);
    }


    // ==================== GUARDAR ====================

    // Delega en el repositorio la persistencia del artículo.
    @Override
    public Articulo guardarArticulo(Articulo articulo) {
        return articuloRepository.save(articulo);
    }


    // =================== ACTUALIZAR ===================

    // Asigna el ID recibido al artículo para actualizar
    // el registro correspondiente en la base de datos.
    @Override
    public Articulo actualizarArticulo(Long id, Articulo articulo) {
        articulo.setId(id);
        return articuloRepository.save(articulo);
    }


    // ==================== ELIMINAR ====================

    // Elimino el artículo correspondiente al ID recibido.
    @Override
    public void eliminarArticulo(Long id) {
        articuloRepository.deleteById(id);
    }
}
