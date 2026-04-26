# 🏗 Explicación de la Arquitectura

La aplicación ha sido desarrollada siguiendo una **Arquitectura Monolítica** basada en el patrón **MVC (Modelo-Vista-Controlador)**, garantizando una separación clara de responsabilidades.

## 📂 Separación en Capas

### 1. Capa de Modelo (`@Entity`)
Representa las entidades del dominio y las tablas en la base de datos.
- **Paciente:** Almacena datos personales y médicos básicos.
- **Medico:** Contiene la información de los especialistas y sus colegiados.
- **Cita:** Entidad relacional que conecta pacientes con médicos en una fecha específica.

### 2. Capa de Repositorio (`@Repository`)
Utiliza **Spring Data JPA** para interactuar con la base de datos MySQL. Define los métodos para realizar operaciones CRUD (Create, Read, Update, Delete) sin necesidad de escribir SQL manual.

### 3. Capa de Servicio (`@Service`)
Contiene la lógica de negocio de la aplicación. Actúa como puente entre los controladores y los repositorios, permitiendo que el código sea reutilizable y fácil de testear.

### 4. Capa de Controlador (`@Controller`)
Gestiona las peticiones HTTP (GET, POST). Se encarga de:
- Recibir datos de los formularios.
- Invocar las validaciones.
- Llamar a la capa de servicio.
- Devolver la vista correspondiente (Thymeleaf) al usuario.

### 5. Capa de Vista (Thymeleaf)
Vistas HTML dinámicas que se renderizan en el servidor. Se utiliza **Thymeleaf Layout Dialect** para mantener un diseño consistente mediante el uso de fragmentos (header, footer, sidebar).
