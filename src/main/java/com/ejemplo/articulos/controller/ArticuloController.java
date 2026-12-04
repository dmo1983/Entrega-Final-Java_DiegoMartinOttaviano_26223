
package com.ejemplo.articulos.controller;

import com.ejemplo.articulos.model.Articulo;
import com.ejemplo.articulos.service.ArticuloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

// Defino el controlador REST de mi aplicación.
// Establezco la ruta base y permito solicitudes
// desde distintos orígenes para una futura integración.
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/articulos")
public class ArticuloController {

    private final ArticuloService articuloService;

    // Inyecta el servicio mediante el constructor
    // para acceder a las operaciones CRUD.
    @Autowired
    public ArticuloController(ArticuloService articuloService) {
        this.articuloService = articuloService;
    }


    // ==================== LISTAR ====================

    // Devuelve todos los artículos almacenados.
    @GetMapping
    public List<Articulo> listar() {
        return articuloService.listarArticulos();
    }


    // ==================== BUSCAR ====================

    // Busca un artículo por su ID.

    @GetMapping("/{id}")
    public ResponseEntity<Articulo> obtenerPorId(@PathVariable Long id) {
        return articuloService.obtenerArticuloPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    // ==================== CREAR ====================

    // Recibe los datos del artículo en formato JSON
    // y delega su almacenamiento en el servicio.
    @PostMapping
    public Articulo crear(@RequestBody Articulo articulo) {
        return articuloService.guardarArticulo(articulo);
    }


    // =================== ACTUALIZAR ===================

    // Verifica existencia de articulo antes de actualizarlo.

    @PutMapping("/{id}")
    public ResponseEntity<Articulo> actualizar(
            @PathVariable Long id,
            @RequestBody Articulo articulo) {

        if (articuloService.obtenerArticuloPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                articuloService.actualizarArticulo(id, articulo));
    }


    // ==================== ELIMINAR ====================

    // Verifica que el artículo exista antes de eliminarlo.

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        if (articuloService.obtenerArticuloPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        articuloService.eliminarArticulo(id);

        return ResponseEntity.noContent().build();
    }
}
