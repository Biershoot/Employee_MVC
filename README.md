# 📋 Employee MVC - Sistema de Gestión de Empleados

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-green)
![Maven](https://img.shields.io/badge/Maven-4.0.0-blue)
![H2](https://img.shields.io/badge/H2-Database-lightblue)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Template%20Engine-green)

## 📖 Descripción del Proyecto

**Employee MVC** es una aplicación web completa desarrollada con Spring Boot que implementa un sistema de gestión de empleados utilizando el patrón arquitectónico **MVC (Modelo-Vista-Controlador)**. 

La aplicación proporciona una interfaz web intuitiva para realizar operaciones **CRUD** (Crear, Leer, Actualizar, Eliminar) sobre un catálogo de empleados, con persistencia en base de datos H2 y plantillas Thymeleaf para la capa de presentación.

Este proyecto fue desarrollado como parte de un ejercicio académico para demostrar el dominio de tecnologías Java empresariales y patrones de diseño MVC.

## 🏗️ Arquitectura del Sistema

### Patrón MVC Implementado

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│     VISTA       │    │   CONTROLADOR   │    │     MODELO      │
│                 │    │                 │    │                 │
│ • Thymeleaf     │◄──►│ • @Controller   │◄──►│ • Entidades JPA │
│ • HTML/CSS      │    │ • Endpoints     │    │ • Repositorios  │
│ • JavaScript    │    │ • Lógica Web    │    │ • Servicios     │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

### Estructura de Capas

1. **Capa de Presentación** (Vista)
   - Templates Thymeleaf (`list-employees.html`, `add-edit-employee.html`)
   - Bootstrap 5 para diseño responsive

2. **Capa de Control** (Controlador)
   - `EmployeeMvcController`: Maneja las peticiones HTTP y coordina las respuestas

3. **Capa de Negocio** (Servicio)
   - `EmployeeService`: Contiene la lógica de negocio y coordina las operaciones

4. **Capa de Persistencia** (Modelo)
   - `EmployeeEntity`: Entidad JPA que mapea la tabla de empleados
   - `EmployeeRepository`: Repositorio para operaciones de base de datos

## 🚀 Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17 | Lenguaje de programación principal |
| **Spring Boot** | 3.5.6 | Framework principal y configuración automática |
| **Spring Web MVC** | - | Patrón MVC y manejo de peticiones HTTP |
| **Spring Data JPA** | - | Persistencia de datos y mapeo objeto-relacional |
| **Thymeleaf** | - | Motor de plantillas para vistas HTML |
| **H2 Database** | - | Base de datos en memoria para desarrollo |
| **Bootstrap** | 5.1.3 | Framework CSS para diseño responsive |
| **Maven** | 4.0.0 | Gestión de dependencias y construcción |
| **JUnit 5** | - | Framework de testing |

## 📁 Estructura del Proyecto

```
employee-mvc/
│
├── src/
│   ├── main/
│   │   ├── java/com/iassoftware/employeemvc/
│   │   │   ├── EmployeeMvcApplication.java      # Clase principal
│   │   │   ├── controller/
│   │   │   │   └── EmployeeMvcController.java   # Controlador MVC
│   │   │   ├── service/
│   │   │   │   └── EmployeeService.java         # Lógica de negocio
│   │   │   ├── repository/
│   │   │   │   └── EmployeeRepository.java      # Acceso a datos
│   │   │   └── entity/
│   │   │       └── EmployeeEntity.java          # Entidad JPA
│   │   │
│   │   └── resources/
│   │       ├── application.properties           # Configuración
│   │       ├── schema.sql                       # Esquema de BD
│   │       ├── data.sql                         # Datos iniciales
│   │       └── templates/                       # Plantillas Thymeleaf
│   │           ├── list-employees.html          # Lista de empleados
│   │           └── add-edit-employee.html       # Formulario empleado
│   │
│   └── test/
│       └── java/com/iassoftware/employeemvc/
│           └── EmployeeMvcApplicationTests.java # Tests de integración
│
├── pom.xml                                      # Configuración Maven
└── README.md                                    # Este archivo
```

## ⚙️ Configuración de la Aplicación

### Base de Datos H2
```properties
# Configuración en application.properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

### Características de Configuración
- **Base de datos en memoria**: Los datos se reinician en cada ejecución
- **Consola H2 habilitada**: Acceso directo a la base de datos para inspección
- **Auto-creación de esquema**: Hibernate genera las tablas automáticamente
- **Datos de prueba**: Se cargan 5 empleados de ejemplo al iniciar

## 🔧 Instalación y Ejecución

### Prerrequisitos
- **Java 17** o superior
- **Maven 3.6+** (opcional, se incluye wrapper)

### Pasos de Instalación

1. **Clonar o descargar el proyecto**
   ```bash
   # Si tienes el código en un repositorio
   git clone <repository-url>
   cd employee-mvc
   ```

2. **Compilar el proyecto**
   ```bash
   # En Windows
   .\mvnw.cmd clean install
   
   # En Linux/Mac
   ./mvnw clean install
   ```

3. **Ejecutar la aplicación**
   ```bash
   # En Windows
   .\mvnw.cmd spring-boot:run
   
   # En Linux/Mac
   ./mvnw spring-boot:run
   ```

4. **Acceder a la aplicación**
   - **Aplicación web**: [http://localhost:8080](http://localhost:8080)
   - **Consola H2**: [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
     - JDBC URL: `jdbc:h2:mem:testdb`
     - Usuario: `sa`
     - Contraseña: (vacía)

## 🎯 Funcionalidades Principales

### 1. **Lista de Empleados** (`GET /`)
- Visualización de todos los empleados en formato tabla
- Botones de acción para cada empleado (Editar/Eliminar)
- Botón para agregar nuevo empleado
- Diseño responsive con Bootstrap

### 2. **Crear Empleado** (`GET /new`)
- Formulario para ingreso de nuevo empleado
- Validación HTML5 de campos
- Campos: Nombre, Apellido, Email

### 3. **Editar Empleado** (`GET /edit/{id}`)
- Formulario pre-llenado con datos existentes
- Misma interfaz que creación pero con datos cargados
- Actualización de empleado existente

### 4. **Guardar Empleado** (`POST /save`)
- Procesamiento unificado para crear/actualizar
- Redirección automática a lista después de guardar
- Validación de datos del lado del servidor

### 5. **Eliminar Empleado** (`GET /delete/{id}`)
- Eliminación con confirmación JavaScript
- Redirección automática a lista después de eliminar
- Operación irreversible

## 🌐 Endpoints de la API

| Método | Endpoint | Descripción | Vista |
|--------|----------|-------------|-------|
| `GET` | `/` | Lista todos los empleados | `list-employees.html` |
| `GET` | `/new` | Formulario nuevo empleado | `add-edit-employee.html` |
| `GET` | `/edit/{id}` | Formulario editar empleado | `add-edit-employee.html` |
| `POST` | `/save` | Guarda empleado (crear/actualizar) | Redirect a `/` |
| `GET` | `/delete/{id}` | Elimina empleado | Redirect a `/` |

## 📊 Modelo de Datos

### Entidad Employee
```sql
CREATE TABLE employees (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL
);
```

### Datos de Ejemplo
La aplicación incluye 5 empleados de prueba:
- Juan Garcia (juan.garcia@email.com)
- Maria Lopez (maria.lopez@email.com)
- Carlos Rodriguez (carlos.rodriguez@email.com)
- Ana Martinez (ana.martinez@email.com)
- Luis Sanchez (luis.sanchez@email.com)

## 🧪 Testing

### Ejecutar Tests
```bash
# Ejecutar todos los tests
.\mvnw.cmd test

# Ejecutar tests con reporte detallado
.\mvnw.cmd test -Dmaven.test.failure.ignore=true
```

### Tipos de Tests
- **Tests de Integración**: Verifican que el contexto de Spring Boot se carga correctamente
- **Tests de Contexto**: Validan la configuración de beans y dependencias

## 🔍 Monitoreo y Debugging

### Consola H2
La aplicación incluye acceso a la consola web de H2 para inspección directa de datos:

1. Acceder a: http://localhost:8080/h2-console
2. Configurar conexión:
   - **JDBC URL**: `jdbc:h2:mem:testdb`
   - **Usuario**: `sa`
   - **Contraseña**: (vacía)
3. Ejecutar consultas SQL directamente

### Logs de Aplicación
Spring Boot proporciona logging automático. Los logs aparecen en la consola durante la ejecución.

## 🚀 Posibles Mejoras y Extensiones

### Mejoras de Funcionalidad
- [ ] Búsqueda y filtrado de empleados
- [ ] Paginación para listas grandes
- [ ] Validación avanzada de email
- [ ] Campos adicionales (teléfono, dirección, departamento)
- [ ] Soft delete en lugar de eliminación permanente

### Mejoras Técnicas
- [ ] API REST para consumo por otras aplicaciones
- [ ] Base de datos persistente (PostgreSQL, MySQL)
- [ ] Autenticación y autorización
- [ ] Tests unitarios completos
- [ ] Dockerización de la aplicación
- [ ] Profiles para diferentes entornos

### Mejoras de UI/UX
- [ ] Confirmación mejorada para eliminaciones
- [ ] Mensajes de éxito/error más detallados
- [ ] Ordenamiento de columnas
- [ ] Exportación de datos (CSV, PDF)

## 👨‍🎓 Información Académica

**Proyecto desarrollado por:** Alejandro Arango Calderón  
**Nivel académico:** Estudiante de 4to Semestre - Ingeniería de Software y Datos  
**Propósito:** Proyecto académico para demostrar competencias en:
- Desarrollo web con Spring Boot
- Implementación del patrón MVC
- Manejo de bases de datos con JPA/Hibernate
- Desarrollo de interfaces web con Thymeleaf
- Aplicación de buenas prácticas de documentación

**Versión:** 1.0  
**Fecha de desarrollo:** Octubre 2025

## 🎯 Objetivos de Aprendizaje Cumplidos

✅ **Arquitectura de Software**: Implementación correcta del patrón MVC  
✅ **Frameworks Java**: Dominio de Spring Boot y sus módulos  
✅ **Persistencia de Datos**: Uso de JPA/Hibernate para mapeo objeto-relacional  
✅ **Desarrollo Web**: Creación de interfaces responsivas con Thymeleaf y Bootstrap  
✅ **Testing**: Implementación de pruebas de integración  
✅ **Documentación**: Documentación completa con Javadoc y README detallado  

## 📚 Recursos Adicionales

- [Documentación Spring Boot](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
- [Guía Spring MVC](https://docs.spring.io/spring-framework/docs/current/reference/html/web.html)
- [Documentación Thymeleaf](https://www.thymeleaf.org/documentation.html)
- [Spring Data JPA](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
