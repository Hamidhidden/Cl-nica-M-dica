# 📊 Diagramas Técnicos

A continuación se presentan los diagramas que describen la estructura y el comportamiento del sistema.

## 1. Diagrama de Clases (UML)
Describe las entidades principales y sus atributos.

```mermaid
classDiagram
    class Paciente {
        +Long id
        +String nombre
        +String apellidos
        +String dni
        +String email.04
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
    Paciente "1" -- "*" Cita : tiene
    Medico "1" -- "*" Cita : atiende
```

## 2. Modelo Entidad-Relación (ER)
Estructura física de la base de datos MySQL.

```mermaid
erDiagram
    PACIENTE ||--o{ CITA : tiene
    MEDICO ||--o{ CITA : atiende
    PACIENTE {
        bigint id PK
        varchar nombre
        varchar apellidos
        varchar dni
    }
    MEDICO {
        bigint id PK
        varchar nombre
        varchar apellidos
    }
    CITA {
        bigint id PK
        datetime fecha_hora
        bigint paciente_id FK
        bigint medico_id FK
    }
```

### 2.1 Representación Visual del Modelo ER
![Diagrama ER](../../docs/diagrama_er.png)

## 3. Diagrama de Secuencia (Flujo de Cita)
Muestra la interacción entre capas al guardar una nueva cita.

```mermaid
sequenceDiagram
    participant U as Usuario
    participant C as CitaController
    participant S as CitaService
    participant DB as MySQL

    U->>C: POST /citas/guardar
    C->>S: guardarCita(cita)
    S->>DB: INSERT INTO cita
    DB-->>S: Confirmación
    S-->>C: Objeto Guardado
    C-->>U: Redirección (Success)
```
