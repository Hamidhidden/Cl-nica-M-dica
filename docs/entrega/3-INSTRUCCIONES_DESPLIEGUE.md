# 🐳 Instrucciones de Despliegue

Este proyecto está configurado para ser desplegado de forma rápida y sencilla utilizando **Docker**, lo que garantiza que funcione en cualquier sistema operativo (Windows, Linux, macOS).

## 📋 Requisitos Previos
- Tener instalado **Docker Desktop** o **Docker Engine**.
- Tener instalado **Docker Compose**.

## 🚀 Pasos para la Ejecución Local

1. **Descargar el proyecto:** Asegúrate de tener todos los archivos en una carpeta local.
2. **Abrir la terminal:** Sitúate en la raíz del proyecto (donde está el archivo `docker-compose.yml`).
3. **Lanzar los contenedores:**
   Ejecuta el siguiente comando:
   ```bash
   docker-compose up -d --build
   ```
4. **Acceso a la aplicación:**
   Una vez que los contenedores estén activos, abre tu navegador y entra en:
   👉 **http://localhost:8084**

5. **Gestión de Base de Datos:**
   Para acceder a la base de datos visualmente a través de phpMyAdmin:
   👉 **http://localhost:8083** (Usuario: `root` / Pass: `root`)

## 🛠 Despliegue en Servidor Linux (Ubuntu)
El proceso es idéntico. Solo necesitas clonar el repositorio en el servidor Ubuntu y ejecutar el comando `docker-compose up -d`. La aplicación se expondrá automáticamente en el puerto configurado.
