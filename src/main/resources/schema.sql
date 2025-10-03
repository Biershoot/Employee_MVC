-- ========================================
-- ESQUEMA DE BASE DE DATOS - EMPLOYEE MVC
-- ========================================
--
-- Este archivo define la estructura de la base de datos para la aplicación
-- Employee MVC. Se ejecuta automáticamente al iniciar la aplicación si
-- spring.jpa.hibernate.ddl-auto está configurado apropiadamente.
--
-- Desarrollado por: Alejandro Arango Calderón
-- Estudiante de 4to Semestre - Ingeniería de Software y Datos
-- Propósito: Proyecto académico para demostrar:
--   * Diseño de esquemas de base de datos
--   * Definición de restricciones y tipos de datos
--   * Creación de tablas con claves primarias auto-incrementales
--   * Aplicación de buenas prácticas en nomenclatura de BD
--
-- Versión: 1.0
-- Fecha: Octubre 2025
--
-- Nota: Este archivo es opcional ya que Hibernate puede generar
-- automáticamente las tablas basándose en las entidades JPA.

-- Crear tabla employees si no existe
-- Esta tabla almacena la información básica de los empleados
-- Demuestra el uso de:
-- * Claves primarias auto-incrementales (IDENTITY)
-- * Restricciones NOT NULL para campos obligatorios
-- * Restricciones UNIQUE para evitar duplicados
-- * Convenciones de nomenclatura snake_case para columnas
CREATE TABLE IF NOT EXISTS employees (
    -- Identificador único del empleado (clave primaria)
    -- Se auto-incrementa automáticamente usando estrategia IDENTITY
    id BIGINT AUTO_INCREMENT PRIMARY KEY,

    -- Nombre del empleado
    -- Campo obligatorio, máximo 100 caracteres
    -- Mapea con el campo firstName de la entidad Java
    first_name VARCHAR(100) NOT NULL,

    -- Apellido del empleado
    -- Campo obligatorio, máximo 100 caracteres
    -- Mapea con el campo lastName de la entidad Java
    last_name VARCHAR(100) NOT NULL,

    -- Dirección de correo electrónico
    -- Campo obligatorio y único, máximo 255 caracteres
    -- La restricción UNIQUE previene emails duplicados
    email VARCHAR(255) UNIQUE NOT NULL
);
