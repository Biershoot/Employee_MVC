package com.iassoftware.employeemvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación Employee MVC.
 *
 * Esta aplicación Spring Boot proporciona un sistema completo de gestión de empleados
 * usando el patrón MVC (Modelo-Vista-Controlador) con las siguientes características:
 *
 * <ul>
 *   <li>Gestión completa de empleados (CRUD)</li>
 *   <li>Interfaz web con Thymeleaf</li>
 *   <li>Base de datos H2 en memoria</li>
 *   <li>API REST para operaciones de empleados</li>
 * </ul>
 *
 * <p>La aplicación se ejecuta en el puerto 8080 por defecto y proporciona:</p>
 * <ul>
 *   <li>Interfaz web en: http://localhost:8080</li>
 *   <li>Consola H2 en: http://localhost:8080/h2-console</li>
 * </ul>
 *
 * <p>Este proyecto fue desarrollado como parte del aprendizaje de tecnologías
 * Java empresariales en el contexto académico, aplicando conceptos de:</p>
 * <ul>
 *   <li>Spring Boot y su ecosistema</li>
 *   <li>Patrón de diseño MVC</li>
 *   <li>Persistencia con JPA/Hibernate</li>
 *   <li>Desarrollo web con plantillas Thymeleaf</li>
 * </ul>
 *
 * @author Alejandro Arango Calderón - Estudiante de 4to Semestre, Ingeniería de Software y Datos
 * @version 1.0
 * @since 1.0
 */
@SpringBootApplication
public class EmployeeMvcApplication {

    /**
     * Método principal que inicia la aplicación Spring Boot.
     *
     * <p>Este método configura y ejecuta el contexto de Spring Boot,
     * inicializando todos los componentes necesarios incluyendo:</p>
     * <ul>
     *   <li>Configuración de base de datos H2</li>
     *   <li>Repositorios JPA</li>
     *   <li>Controladores MVC</li>
     *   <li>Motor de plantillas Thymeleaf</li>
     * </ul>
     *
     * @param args argumentos de línea de comandos pasados a la aplicación
     */
    public static void main(String[] args) {
        SpringApplication.run(EmployeeMvcApplication.class, args);
    }

}
