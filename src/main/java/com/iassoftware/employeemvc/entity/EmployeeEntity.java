package com.iassoftware.employeemvc.entity;

import jakarta.persistence.*;

/**
 * Entidad JPA que representa un empleado en el sistema.
 *
 * <p>Esta clase mapea la tabla 'employees' en la base de datos y contiene
 * toda la información básica de un empleado incluyendo nombre, apellido y email.
 * Utiliza JPA/Hibernate para el mapeo objeto-relacional.</p>
 *
 * <p>La tabla se crea automáticamente usando las configuraciones de Hibernate
 * definidas en application.properties con la estrategia 'update'.</p>
 *
 * <p>Esta implementación forma parte del aprendizaje de:</p>
 * <ul>
 *   <li>Anotaciones JPA para mapeo objeto-relacional</li>
 *   <li>Generación automática de IDs con estrategia IDENTITY</li>
 *   <li>Convenciones de nomenclatura de columnas en base de datos</li>
 *   <li>Implementación de entidades con constructores y métodos accesores</li>
 * </ul>
 *
 * @author Alejandro Arango Calderón - Estudiante de 4to Semestre, Ingeniería de Software y Datos
 * @version 1.0
 * @since 1.0
 * @see jakarta.persistence.Entity
 */
@Entity
@Table(name = "employees")
public class EmployeeEntity {

    /**
     * Identificador único del empleado.
     *
     * <p>Se genera automáticamente usando la estrategia IDENTITY,
     * lo que significa que la base de datos asigna el valor automáticamente
     * mediante auto-incremento.</p>
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    /**
     * Nombre del empleado.
     *
     * <p>Campo obligatorio que almacena el primer nombre del empleado.
     * Se mapea a la columna 'first_name' en la base de datos.</p>
     */
    @Column(name = "first_name")
    private String firstName;

    /**
     * Apellido del empleado.
     *
     * <p>Campo obligatorio que almacena el apellido del empleado.
     * Se mapea a la columna 'last_name' en la base de datos.</p>
     */
    @Column(name = "last_name")
    private String lastName;

    /**
     * Dirección de correo electrónico del empleado.
     *
     * <p>Campo obligatorio que debe contener una dirección de email válida.
     * Se mapea a la columna 'email' en la base de datos.</p>
     */
    @Column(name = "email")
    private String email;

    /**
     * Constructor por defecto requerido por JPA.
     *
     * <p>JPA requiere un constructor sin argumentos para crear instancias
     * de la entidad durante las operaciones de base de datos.</p>
     */
    public EmployeeEntity() {}

    /**
     * Constructor con parámetros para crear un nuevo empleado.
     *
     * <p>Útil para crear instancias de empleado con datos iniciales.
     * El ID se asigna automáticamente por la base de datos.</p>
     *
     * @param firstName el nombre del empleado
     * @param lastName el apellido del empleado
     * @param email la dirección de correo electrónico del empleado
     */
    public EmployeeEntity(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    /**
     * Obtiene el ID único del empleado.
     *
     * @return el identificador único del empleado
     */
    public Long getId() {
        return id;
    }

    /**
     * Establece el ID del empleado.
     *
     * <p>Normalmente no se usa directamente ya que el ID se genera automáticamente,
     * pero es necesario para el mapeo JPA.</p>
     *
     * @param id el identificador único del empleado
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Obtiene el nombre del empleado.
     *
     * @return el nombre del empleado
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Establece el nombre del empleado.
     *
     * @param firstName el nombre del empleado a establecer
     */
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    /**
     * Obtiene el apellido del empleado.
     *
     * @return el apellido del empleado
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Establece el apellido del empleado.
     *
     * @param lastName el apellido del empleado a establecer
     */
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    /**
     * Obtiene el email del empleado.
     *
     * @return la dirección de correo electrónico del empleado
     */
    public String getEmail() {
        return email;
    }

    /**
     * Establece el email del empleado.
     *
     * @param email la dirección de correo electrónico del empleado a establecer
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Representación en cadena de texto del empleado.
     *
     * <p>Útil para debugging y logging. Incluye todos los campos principales
     * del empleado en un formato legible.</p>
     *
     * @return una representación en string del objeto empleado
     */
    @Override
    public String toString() {
        return "EmployeeEntity{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
