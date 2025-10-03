package com.iassoftware.employeemvc.controller;

import com.iassoftware.employeemvc.entity.EmployeeEntity;
import com.iassoftware.employeemvc.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador MVC para la gestión de empleados.
 *
 * <p>Este controlador maneja todas las peticiones HTTP relacionadas con la gestión
 * de empleados en la aplicación web. Implementa el patrón MVC (Modelo-Vista-Controlador)
 * donde actúa como el controlador que:</p>
 *
 * <ul>
 *   <li>Recibe las peticiones HTTP del navegador</li>
 *   <li>Coordina con el servicio para obtener/modificar datos</li>
 *   <li>Prepara los datos para las vistas</li>
 *   <li>Retorna el nombre de la vista Thymeleaf correspondiente</li>
 * </ul>
 *
 * <p>Endpoints disponibles:</p>
 * <ul>
 *   <li>{@code GET /} - Lista todos los empleados</li>
 *   <li>{@code GET /new} - Formulario para nuevo empleado</li>
 *   <li>{@code GET /edit/{id}} - Formulario para editar empleado</li>
 *   <li>{@code POST /save} - Guarda empleado (nuevo o actualizado)</li>
 *   <li>{@code GET /delete/{id}} - Elimina empleado</li>
 * </ul>
 *
 * @author Alejandro Arango Calderón - Estudiante de Ingeniería de Software y Datos
 * @version 1.0
 * @since 1.0
 * @see com.iassoftware.employeemvc.service.EmployeeService
 * @see com.iassoftware.employeemvc.entity.EmployeeEntity
 */
@Controller
public class EmployeeMvcController {

    /**
     * Servicio de empleados para operaciones de negocio.
     *
     * <p>Inyectado automáticamente por Spring. Proporciona todas las
     * operaciones de negocio necesarias para la gestión de empleados.</p>
     */
    @Autowired
    private EmployeeService employeeService;

    /**
     * Muestra la lista de todos los empleados.
     *
     * <p>Endpoint principal de la aplicación que muestra una tabla con todos
     * los empleados registrados en el sistema. Cada empleado se muestra con
     * botones para editar y eliminar.</p>
     *
     * <p>El modelo se enriquece con la lista de empleados que será utilizada
     * por la plantilla Thymeleaf para renderizar la tabla.</p>
     *
     * @param model el modelo de Spring MVC para pasar datos a la vista
     * @return el nombre de la vista "list-employees" para renderizar la lista
     * @see EmployeeService#getAllEmployees()
     */
    @GetMapping("/")
    public String listEmployees(Model model) {
        // Obtener todos los empleados del servicio
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "list-employees";
    }

    /**
     * Muestra el formulario para crear un nuevo empleado.
     *
     * <p>Prepara un objeto EmployeeEntity vacío y lo añade al modelo para
     * que el formulario pueda hacer binding de los datos. Este mismo formulario
     * se reutiliza para edición, pero en este caso con un objeto vacío.</p>
     *
     * @param model el modelo de Spring MVC para pasar datos a la vista
     * @return el nombre de la vista "add-edit-employee" para mostrar el formulario
     */
    @GetMapping("/new")
    public String showNewEmployeeForm(Model model) {
        // Crear un nuevo objeto empleado vacío para el formulario
        model.addAttribute("employee", new EmployeeEntity());
        return "add-edit-employee";
    }

    /**
     * Muestra el formulario para editar un empleado existente.
     *
     * <p>Busca el empleado por su ID y lo añade al modelo para que el formulario
     * se pre-llene con los datos existentes. Utiliza la misma vista que el
     * formulario de creación, pero con datos pre-cargados.</p>
     *
     * <p>Si el empleado no existe, el objeto será null y la vista podría
     * mostrar un error o redirigir (dependiendo de la implementación de la vista).</p>
     *
     * @param id el identificador único del empleado a editar
     * @param model el modelo de Spring MVC para pasar datos a la vista
     * @return el nombre de la vista "add-edit-employee" para mostrar el formulario
     * @see EmployeeService#findById(Long)
     */
    @GetMapping("/edit/{id}")
    public String showEditEmployeeForm(@PathVariable Long id, Model model) {
        // Buscar el empleado por ID y añadirlo al modelo
        EmployeeEntity employee = employeeService.findById(id);
        model.addAttribute("employee", employee);
        return "add-edit-employee";
    }

    /**
     * Procesa el formulario de guardar empleado.
     *
     * <p>Este método maneja tanto la creación de nuevos empleados como la
     * actualización de empleados existentes. Spring MVC automáticamente hace
     * binding de los datos del formulario al objeto EmployeeEntity.</p>
     *
     * <p>El comportamiento se determina por la presencia del ID:</p>
     * <ul>
     *   <li>Si ID es null o 0: se crea un nuevo empleado</li>
     *   <li>Si ID tiene valor: se actualiza el empleado existente</li>
     * </ul>
     *
     * <p>Después de guardar, redirige a la página principal para mostrar
     * la lista actualizada de empleados.</p>
     *
     * @param employee el objeto empleado con los datos del formulario
     * @return redirection a la página principal ("/")
     * @see EmployeeService#save(EmployeeEntity)
     */
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute EmployeeEntity employee) {
        // Guardar el empleado (nuevo o actualizado)
        employeeService.save(employee);
        // Redirigir a la lista principal después de guardar
        return "redirect:/";
    }

    /**
     * Elimina un empleado del sistema.
     *
     * <p>Elimina permanentemente el empleado con el ID especificado.
     * Después de la eliminación, redirige a la página principal para
     * mostrar la lista actualizada sin el empleado eliminado.</p>
     *
     * <p><strong>Nota:</strong> Esta operación es irreversible. En una
     * aplicación de producción, se podría considerar implementar un
     * "soft delete" o confirmación adicional.</p>
     *
     * @param id el identificador único del empleado a eliminar
     * @return redirection a la página principal ("/")
     * @see EmployeeService#delete(Long)
     */
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        // Eliminar el empleado por ID
        employeeService.delete(id);
        // Redirigir a la lista principal después de eliminar
        return "redirect:/";
    }
}
