# 🏥 Proyecto Transversal Final - Clínica Médica

Este proyecto es una aplicación web monolítica desarrollada para la gestión de una clínica médica, cumpliendo con los requisitos del Proyecto Transversal Final de DAW/DAM.

**Alumno:** Hamidreza Kamalvand  
**Email:** hamidkamalvand12@gmail.com

## 🚀 Tecnologías Utilizadas
- **Backend:** Java 17, Spring Boot 3.x, Spring Data JPA, Hibernate Validation.
- **Frontend:** Thymeleaf, HTML5 Semántico, Bootstrap 5 (Totalmente Responsive).
- **Base de Datos:** MySQL 8.0.
- **Despliegue:** Docker y Docker Compose.

## 🏗 Arquitectura
La aplicación sigue el patrón arquitectónico **MVC (Modelo - Vista - Controlador)**:
- **Modelos (`@Entity`)**: Representan las tablas de la base de datos (`Paciente`, `Medico`, `Cita`).
- **Repositorios (`@Repository`)**: Gestionan la persistencia y consultas a la base de datos usando Spring Data JPA.
- **Servicios (`@Service`)**: Contienen la lógica de negocio y actúan como intermediarios entre los controladores y los repositorios. Mantienen el código limpio y modular.
- **Controladores (`@Controller`)**: Atienden las peticiones HTTP (GET, POST), gestionan las validaciones de entrada (`@Valid`) y renderizan las vistas dinámicas con Thymeleaf.

## 🐳 Instrucciones de Despliegue (Docker)
Para ejecutar la aplicación en un entorno Linux, Windows o macOS con Docker:

1. Asegúrate de tener **Docker** y **Docker Compose** instalados y en ejecución.
2. Abre una terminal en la raíz del proyecto (donde se encuentra `docker-compose.yml`).
3. Ejecuta el comando:
   ```bash
   docker-compose up -d --build
   ```
4. La base de datos MySQL se inicializará (incluyendo datos de prueba desde `docs/clinica.sql`) y la aplicación Spring Boot se compilará y desplegará en el puerto **8080**.
5. Accede a la aplicación desde tu navegador web:
   👉 **http://localhost:8080**

## 📊 Diagramas

### Diagrama de Clases (UML)
```mermaid
classDiagram
    class Paciente {
        +Long id
        +String nombre
        +String apellidos
        +String dni
        +String email
        +String telefono
    }
    class Medico {
        +Long id
        +String nombre
        +String apellidos
        +String especialidad
        +String numeroColegiado
    }
    class Cita {
        +Long id
        +LocalDateTime fechaHora
        +String motivo
        +EstadoCita estado
    }
    class EstadoCita {
        <<enumeration>>
        PENDIENTE
        COMPLETADA
        CANCELADA
    }
    Paciente "1" -- "*" Cita : tiene
    Medico "1" -- "*" Cita : atiende
    Cita --> EstadoCita : tiene estado
```

### Modelo Entidad-Relación (ER)
```mermaid
erDiagram
    PACIENTE ||--o{ CITA : tiene
    MEDICO ||--o{ CITA : atiende
    PACIENTE {
        bigint id PK
        varchar nombre
        varchar apellidos
        varchar dni
        varchar email
        varchar telefono
    }
    MEDICO {
        bigint id PK
        varchar nombre
        varchar apellidos
        varchar especialidad
        varchar numero_colegiado
    }
    CITA {
        bigint id PK
        datetime fecha_hora
        varchar motivo
        varchar estado
        bigint paciente_id FK
        bigint medico_id FK
    }
```

### Diagrama de Secuencia (Flujo de Cita)
```mermaid
sequenceDiagram
    participant U as Usuario/Admin
    participant C as CitaController
    participant S as CitaService
    participant R as CitaRepository
    participant DB as MySQL

    U->>C: POST /citas/guardar
    activate C
    C->>S: guardarCita(cita)
    activate S
    S->>R: save(cita)
    activate R
    R->>DB: INSERT INTO cita...
    DB-->>R: Confirmación
    R-->>S: Objeto Cita
    deactivate R
    S-->>C: Objeto Guardado
    deactivate S
    C-->>U: Redirección /citas (Success)
    deactivate C
```

