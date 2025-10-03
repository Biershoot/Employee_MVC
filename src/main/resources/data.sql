-- ==========================================
-- DATOS INICIALES - EMPLOYEE MVC
-- ==========================================
--
-- Este archivo contiene los datos de prueba que se insertan automáticamente
-- en la base de datos cuando la aplicación se inicia. Es útil para:
-- - Desarrollo y testing
-- - Demostración de la aplicación
-- - Pruebas de integración
-- - Validación de funcionalidades CRUD
--
-- Desarrollado por: Alejandro Arango Calderón
-- Estudiante de 4to Semestre - Ingeniería de Software y Datos
-- Propósito: Proyecto académico para demostrar:
--   * Inserción de datos iniciales en aplicaciones Spring Boot
--   * Uso de scripts SQL para poblar bases de datos
--   * Creación de datasets de prueba para desarrollo
--   * Buenas prácticas en inicialización de datos
--
-- Los datos se insertan después de que se cree el esquema (schema.sql)
-- y solo si las tablas están vacías.
--
-- Versión: 1.0
-- Fecha: Octubre 2025

-- Insertar empleados de prueba en la tabla employees
-- Estos registros proporcionan datos iniciales para demostrar la funcionalidad
-- de la aplicación sin necesidad de crear empleados manualmente
--
-- Cada registro incluye:
-- * first_name: Nombre del empleado
-- * last_name: Apellido del empleado
-- * email: Dirección de correo única para cada empleado

INSERT INTO employees (first_name, last_name, email) VALUES
-- Empleado 1: Representante masculino del área administrativa
('Juan', 'Garcia', 'juan.garcia@email.com'),

-- Empleado 2: Representante femenina del área de recursos humanos
('Maria', 'Lopez', 'maria.lopez@email.com'),

-- Empleado 3: Representante del área técnica/desarrollo
('Carlos', 'Rodriguez', 'carlos.rodriguez@email.com'),

-- Empleado 4: Representante del área de marketing/ventas
('Ana', 'Martinez', 'ana.martinez@email.com'),

-- Empleado 5: Representante del área de operaciones
('Luis', 'Sanchez', 'luis.sanchez@email.com');
