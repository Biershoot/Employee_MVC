package com.iassoftware.employeemvc.service;

import com.iassoftware.employeemvc.entity.EmployeeEntity;
import com.iassoftware.employeemvc.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio de negocio para la gestión de empleados.
 *
 * <p>Esta clase implementa la lógica de negocio para las operaciones relacionadas
 * con empleados. Actúa como una capa intermedia entre el controlador y el repositorio,
 * proporcionando una abstracción de alto nivel para las operaciones de datos.</p>
 *
 * <p>Responsabilidades principales:</p>
 * <ul>
 *   <li>Coordinar las operaciones CRUD de empleados</li>
 *   <li>Aplicar reglas de negocio (si las hay)</li>
 *   <li>Manejar transacciones (automáticamente por Spring)</li>
 *   <li>Proporcionar una interfaz limpia para el controlador</li>
 * </ul>
 *
 * <p>Esta implementación demuestra el aprendizaje de:</p>
 * <ul>
 *   <li>Patrón Service Layer para separación de responsabilidades</li>
 *   <li>Inyección de dependencias con @Autowired</li>
 *   <li>Manejo transaccional automático con Spring Boot</li>
 *   <li>Arquitectura en capas (Controller -> Service -> Repository)</li>
 * </ul>
 *
 * <p>Todas las operaciones son transaccionales por defecto gracias a la
 * configuración de Spring Boot.</p>
 *
 * @author Alejandro Arango Calderón - Estudiante de 4to Semestre, Ingeniería de Software y Datos
 * @version 1.0
 * @since 1.0
 * @see com.iassoftware.employeemvc.entity.EmployeeEntity
 * @see com.iassoftware.employeemvc.repository.EmployeeRepository
 */
@Service
public class EmployeeService {

    /**
     * Repositorio para acceso a datos de empleados.
     *
     * <p>Inyectado automáticamente por Spring usando @Autowired.
     * Proporciona todas las operaciones de base de datos necesarias.</p>
     */
    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * Obtiene todos los empleados del sistema.
     *
     * <p>Recupera una lista completa de todos los empleados almacenados
     * en la base de datos. El resultado se convierte de Iterable a List
     * para facilitar su uso en las vistas.</p>
     *
     * @return una lista con todos los empleados del sistema
     * @see EmployeeRepository#findAll()
     */
    public List<EmployeeEntity> getAllEmployees() {
        return (List<EmployeeEntity>) employeeRepository.findAll();
    }

    /**
     * Guarda un empleado en la base de datos.
     *
     * <p>Este método maneja tanto la creación de nuevos empleados como
     * la actualización de empleados existentes:</p>
     * <ul>
     *   <li>Si el empleado no tiene ID (o ID es null), se crea un nuevo registro</li>
     *   <li>Si el empleado tiene ID, se actualiza el registro existente</li>
     * </ul>
     *
     * <p>La operación es transaccional y se confirma automáticamente
     * si no ocurren errores.</p>
     *
     * @param employee el empleado a guardar o actualizar
     * @return el empleado guardado con su ID asignado (si es nuevo)
     * @throws IllegalArgumentException si el empleado es null
     * @see EmployeeRepository#save(Object)
     */
    public EmployeeEntity save(EmployeeEntity employee) {
        return employeeRepository.save(employee);
    }

    /**
     * Elimina un empleado por su identificador.
     *
     * <p>Elimina permanentemente el empleado con el ID especificado
     * de la base de datos. La operación es transaccional.</p>
     *
     * <p><strong>Nota:</strong> Si el ID no existe, el método no lanza
     * excepción, simplemente no realiza ninguna operación.</p>
     *
     * @param id el identificador único del empleado a eliminar
     * @throws IllegalArgumentException si el ID es null
     * @see EmployeeRepository#deleteById(Object)
     */
    public void delete(Long id) {
        employeeRepository.deleteById(id);
    }

    /**
     * Busca un empleado por su identificador único.
     *
     * <p>Recupera un empleado específico de la base de datos usando su ID.
     * Este método es útil para operaciones de edición donde se necesita
     * cargar los datos existentes del empleado.</p>
     *
     * @param id el identificador único del empleado a buscar
     * @return el empleado encontrado, o null si no existe un empleado con ese ID
     * @throws IllegalArgumentException si el ID es null
     * @see EmployeeRepository#findById(Object)
     */
    public EmployeeEntity findById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }
}
