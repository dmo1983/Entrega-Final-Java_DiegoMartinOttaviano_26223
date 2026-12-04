
package com.ejemplo.articulos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

// Definimos esta clase como una entidad JPA para poder
// representar y almacenar artículos en la base de datos.
@Entity
@Table(name = "articulo")
public class Articulo {

    // ==================== ATRIBUTOS ====================

    // Definimos el ID como clave primaria y delego en MySQL
    // la generación automática de su valor.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Double precio;


    // ================== CONSTRUCTORES ==================

    // Constructor vacío requerido por JPA para poder
    // instanciar la entidad al recuperar los datos.
    public Articulo() {
    }

    // Constructor que me permite inicializar un artículo
    // con todos sus atributos.
    public Articulo(Long id, String nombre, Double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }


    // ================= GETTERS Y SETTERS =================

    // Utilizamos getters y setters para acceder y modificar
    // los atributos privados, respetando el encapsulamiento.

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }
}
