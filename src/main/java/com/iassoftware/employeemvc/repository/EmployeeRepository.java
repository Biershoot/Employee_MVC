package com.iassoftware.employeemvc.repository;

import com.iassoftware.employeemvc.entity.EmployeeEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la gestión de datos de empleados.
 *
 * <p>Esta interfaz extiende CrudRepository de Spring Data JPA, proporcionando
 * automáticamente todas las operaciones CRUD básicas para la entidad EmployeeEntity:</p>
 *
 * <ul>
 *   <li>{@code save(S entity)} - Guarda una entidad</li>
 *   <li>{@code findById(ID id)} - Busca por ID</li>
 *   <li>{@code findAll()} - Obtiene todas las entidades</li>
 *   <li>{@code count()} - Cuenta el número de entidades</li>
 *   <li>{@code deleteById(ID id)} - Elimina por ID</li>
 *   <li>{@code delete(T entity)} - Elimina una entidad</li>
 *   <li>{@code deleteAll()} - Elimina todas las entidades</li>
 * </ul>
 *
 * <p>Spring Data JPA genera automáticamente la implementación de estos métodos
 * en tiempo de ejecución, eliminando la necesidad de escribir código SQL manual.</p>
 *
 * <p>Este repositorio forma parte del aprendizaje de:</p>
 * <ul>
 *   <li>Spring Data JPA y su capacidad de generación automática de código</li>
 *   <li>Patrón Repository para abstracción de acceso a datos</li>
 *   <li>Operaciones CRUD básicas sin implementación manual</li>
 *   <li>Convenciones de nomenclatura para consultas personalizadas</li>
 * </ul>
 *
 * <p>Puede extenderse con métodos de consulta personalizados usando convenciones
 * de nomenclatura de Spring Data (por ejemplo: findByFirstName, findByEmail, etc.)</p>
 *
 * @author Alejandro Arango Calderón - Estudiante de 4to Semestre, Ingeniería de Software y Datos
 * @version 1.0
 * @since 1.0
 * @see org.springframework.data.repository.CrudRepository
 * @see com.iassoftware.employeemvc.entity.EmployeeEntity
 */
@Repository
public interface EmployeeRepository extends CrudRepository<EmployeeEntity, Long> {

    // Spring Data JPA genera automáticamente la implementación
    // de todos los métodos CRUD básicos basándose en CrudRepository

    // Ejemplos de métodos personalizados que se pueden agregar:
    // List<EmployeeEntity> findByFirstName(String firstName);
    // List<EmployeeEntity> findByLastName(String lastName);
    // Optional<EmployeeEntity> findByEmail(String email);
    // List<EmployeeEntity> findByFirstNameContainingIgnoreCase(String firstName);
}
