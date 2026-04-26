# 🧾 DOCUMENTACIÓN TÉCNICA - CLÍNICA MÉDICA
**Proyecto Transversal Final**
**Alumno:** Hamidreza Kamalvand
**Curso:** 2.º DAW
---

## 🏥 1. Descripción del Proyecto
Este proyecto consiste en una aplicación web para la gestión de una Clínica Médica. Permite administrar de forma eficiente pacientes, médicos y citas médicas, ofreciendo una interfaz moderna y funcionalidades avanzadas como analíticas en tiempo real y notificaciones.

El objetivo principal es digitalizar el flujo de trabajo de una clínica, permitiendo el registro de expedientes, la programación de consultas y el seguimiento del estado de las citas.

## 🚀 2. Tecnologías Utilizadas

### Backend
- **Java 17 / Spring Boot 3.x:** Framework principal.
- **Spring Data JPA:** Persistencia de datos con MySQL.
- **Spring Security:** Gestión de acceso y roles (Admin, Doctor, Paciente).
- **Hibernate Validation:** Validación de formularios.

### Frontend
- **Thymeleaf:** Motor de plantillas dinámicas.
- **Bootstrap 5:** Diseño responsive y UI.
- **HTML5 Semántico / CSS3:** Estructura y diseño premium (Glassmorphism).

### Despliegue
- **Docker & Docker Compose:** Contenerización.
- **MySQL 8.0:** Base de datos relacional.

---

## 🏗 3. Arquitectura del Sistema
La aplicación sigue el patrón **MVC (Modelo-Vista-Controlador)** y una arquitectura de capas:

1. **Modelo (@Entity):** Representa las tablas `Paciente`, `Medico`, `Cita` y `Usuario`.
2. **Repositorio (@Repository):** Interfaces JPA para el acceso a datos.
3. **Servicio (@Service):** Lógica de negocio y reglas del sistema.
4. **Controlador (@Controller):** Manejo de rutas HTTP y flujo de navegación.
5. **Vista (Thymeleaf):** Interfaz de usuario renderizada en servidor.

---

## 📊 4. Diagramas Técnicos

### 4.1 Diagrama de Clases (UML)
```mermaid
classDiagram
    class Paciente {
        +Long id
        +String nombre
        +String apellidos
        +String dni
        +String email
        +String username
    }
    class Medico {
        +Long id
        +String nombre
        +String especialidad
        +String username
    }
    class Cita {
        +Long id
        +LocalDateTime fechaHora
        +EstadoCita estado
    }
    Paciente "1" -- "*" Cita : tiene
    Medico "1" -- "*" Cita : atiende
```

### 4.2 Modelo Entidad-Relación (ER)
```mermaid
erDiagram
    PACIENTE ||--o{ CITA : tiene
    MEDICO ||--o{ CITA : atiende
    USUARIOS ||--|| PACIENTE : vinculado
    USUARIOS ||--|| MEDICO : vinculado
```

![Diagrama ER](docs/diagrama_er.png)

---

## 🐳 5. Instrucciones de Despliegue

### Requisitos
- Docker y Docker Compose instalados.

### Ejecución
1. Sitúate en la carpeta raíz del proyecto.
2. Ejecuta el comando:
   ```bash
   docker-compose up -d --build
   ```
3. Acceso:
   - **App:** http://localhost:8084
   - **Base de Datos (phpMyAdmin):** http://localhost:8083

---

## 🎤 6. Guía para la Defensa
- **Credenciales de prueba:**
  - Admin: `admin` / `admin123`
  - Doctor: `doctor` / `doctor123`
  - Paciente: `paciente` / `123`
- **Puntos clave a destacar:**
  - Seguridad basada en roles y propiedad de registros.
  - Diseño responsive y Premium (UX/UI).
  - Uso de contenedores para un despliegue "Zero-Config".
