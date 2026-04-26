# 🎤 Guía de Defensa del Proyecto (Cheat Sheet)

Esta guía te ayudará a preparar la presentación oral y a responder las preguntas del profesorado con confianza.

## 1. Explicación de la Arquitectura (MVC)
**Pregunta:** ¿Por qué has usado MVC y cómo está organizado?
**Respuesta:** "He utilizado el patrón **Modelo-Vista-Controlador** para asegurar la escalabilidad y el mantenimiento del código. 
- El **Modelo** gestiona los datos con JPA.
- La **Vista** es dinámica gracias a Thymeleaf.
- El **Controlador** coordina la lógica.
Además, he añadido una **capa de Servicio** para separar la lógica de negocio de los controladores, lo que hace que el sistema sea más robusto y fácil de testear."

## 2. Justificación de Decisiones Técnicas

### ¿Por qué Docker?
**Respuesta:** "Docker garantiza que el entorno de desarrollo sea idéntico al de producción. Evita el problema de 'en mi ordenador funciona' y facilita el despliegue en cualquier servidor Linux de forma inmediata."

### ¿Por qué Spring Data JPA en lugar de JDBC puro?
**Respuesta:** "JPA nos permite trabajar con objetos Java en lugar de escribir consultas SQL manuales. Esto acelera el desarrollo, reduce errores y nos da independencia del motor de base de datos (podríamos cambiar de MySQL a PostgreSQL con un solo cambio de configuración)."

### ¿Por qué Thymeleaf + Bootstrap 5?
**Respuesta:** "Buscaba una aplicación **SEO-friendly** y con un rendimiento óptimo. Thymeleaf renderiza en el servidor, lo que es mejor para el SEO, y Bootstrap 5 nos permite un diseño **mobile-first** y totalmente responsive de forma rápida."

## 3. Demostración del Funcionamiento (Flujo recomendado)
1. **Login:** Entra con `admin` / `admin123`.
2. **Dashboard:** Muestra las analíticas (total de pacientes, médicos).
3. **CRUD Paciente:** Crea un nuevo paciente (sube una foto para impresionar).
4. **Citas:** Muestra el calendario y cómo se filtran las citas por estado.
5. **Idioma:** Cambia de Español a Inglés para mostrar la internacionalización (i18n).

## 4. Posibles Preguntas Difíciles

**Q: ¿Cómo manejas la seguridad de las contraseñas?**
*R: "En esta versión los usuarios se cargan mediante un DataInitializer, pero el sistema está preparado para integrar Spring Security con BCrypt para cifrar las contraseñas en la base de datos."*

**Q: ¿Cómo has solucionado el problema del tamaño de las fotos?**
*R: "He configurado el límite de `multipart` en `application.properties` a 10MB para permitir fotos de alta resolución en los expedientes médicos."*

**Q: ¿Qué harías para mejorar el proyecto en el futuro?**
*R: "Añadiría un sistema de Chat con IA para pre-diagnósticos y una integración con pasarelas de pago para las consultas online."*
