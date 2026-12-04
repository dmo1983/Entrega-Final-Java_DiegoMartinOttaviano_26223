


package com.ejemplo.articulos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Proyecto Final Integrador - Talento Tech 2026
 * Comisión Java Backend 26223
 * Alumno: Diego Martín Ottaviano
 *
 * API REST -  Gestión de artículos con Spring Boot y MySQL.
 */

// Indicamos que esta clase es el punto de entrada de Spring Boot.
// Esto  permite la configuración automática y la
// deteccion de los componentes de nuestra aplicaci+on.
@SpringBootApplication
public class ArticuloApiApplication {

    public static void main(String[] args) {

        // Inicio Spring Boot y levanto el servidor Tomcat integrado.
        SpringApplication.run(ArticuloApiApplication.class, args);

        
        // Inicio correcto.
        System.out.println("==============================================");
        System.out.println(" API REST - Gestion de Articulos");
        System.out.println(" Proyecto Final Integrador - Talento Tech 2026 2C - Comisión: 26223 ");
        System.out.println(" Autor: Diego Martín Ottaviano");
        System.out.println(" Servidor iniciado correctamente");
        System.out.println("==============================================");
    }
}
