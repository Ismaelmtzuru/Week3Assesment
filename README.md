API REST de Gestión de Empleados

Este proyecto es una API REST desarrollada con **Spring Boot** para la gestión de empleados y el registro de sus horas trabajadas, utilizando **Oracle Database** como sistema de persistencia.

## 🚀 Tecnologías Utilizadas

* **Java 17**
* **Spring Boot 3.x**
* **Spring Data JPA**: Para el acceso a datos y mapeo objeto-relacional.
* **Oracle Database**: Base de datos relacional.
* **Lombok**: Para la reducción de código repetitivo (Getters, Setters, etc.).
* **Jakarta Persistence (JPA)**: Para la definición de entidades y relaciones.

## 🏗️ Estructura del Proyecto

El proyecto sigue una arquitectura de capas estándar:
1. **Entity**: Definición de los modelos de datos (`Employees`, `EmployeeWorkedHours`, `Jobs`, `Genders`).
2. **Repository**: Interfaces que heredan de `JpaRepository` para operaciones CRUD.
3. **Service**: Capa de lógica de negocio y validaciones.
4. **Controller**: Endpoints REST expuestos para el consumo de la API.

## 📋 Funcionalidades Principales

### Gestión de Empleados
* **Validación de Edad**: No se permite el registro de menores de 18 años.
* **Sanitización de Datos**: Limpieza automática de espacios en blanco en nombres y apellidos.
* **Validación de Duplicados**: Control para evitar registros repetidos por nombre y apellido.
* **Integridad Referencial**: Validación de existencia de puestos (`Jobs`) y géneros (`Genders`) antes de guardar.
* **Eliminación en Cascada**: Al eliminar un empleado, se eliminan automáticamente todos sus registros de horas trabajadas.

### Control de Horas Trabajadas
* **Relación Muchos a Uno**: Un empleado puede tener múltiples registros de horas.
* **Validación de Existencia**: Solo se pueden registrar horas para empleados existentes en la base de datos.

## 🔌 Endpoints Principales

### Empleados (`v1/employees`)
* `GET /todosEmpleados`: Lista todos los empleados.
* `POST /guardarEmpleado`: Registra un nuevo empleado.
* `PUT /editarEmpleado`: Actualiza los datos de un empleado existente.
* `POST /eliminarEmpleado`: Elimina un empleado y sus registros asociados.

### Horas Trabajadas (`v1/workedHours`)
* `GET /ver`: Muestra todos los registros de horas.
* `POST /guardar`: Registra horas para un empleado específico.
* `POST /buscarIndividual`: Busca un registro de horas por su ID.

## 🛠️ Configuración e Instalación

1. Clonar el repositorio:
   ```bash
   git clone [https://github.com/Ismaelmtzuru/Week3Assesment.git](https://github.com/Ismaelmtzuru/Week3Assesment.git)

Configurar la conexión a Oracle en el archivo src/main/resources/application.properties:
El proyecto está configurado para conectar con **Oracle Database 23c Free** (o versiones compatibles con contenedores):
```properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1521/FREEPDB1
spring.datasource.username=C##TU_USUARIO
spring.datasource.password=TU_PASSWORD
```
Nota Técnica: Se utiliza el Service Name /FREEPDB1 para conectar directamente a la PDB (Pluggable Database) por defecto en instalaciones modernas de Oracle, asegurando el aislamiento de los esquemas y la compatibilidad con arquitecturas Multitenant.
Usando Windows, debe de ser
```spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe```

👤 Autor
Ismael Martínez - Ismaelmtzuru

