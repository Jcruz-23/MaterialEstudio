---
tags: [base-de-datos, servidores, arquitectura, web]
type: note
status: active
date: 2026-08-11
dependencies: [Infraestructura Física, Componentes del Servidor]
---

# Arquitectura de Aplicación Web

> [!note] Flujo de una petición web
> Diagrama que muestra cómo una petición HTTP viaja desde el cliente hasta la base de datos.

## Flujo de Petición

```mermaid
graph LR
    A[PC Cliente] -->|HTTPS :443| B[Servidor Web]
    B --> C[Apache/Nginx/HAProxy]
    C --> D[App Web Frontend]
    D --> E[Backend REST API]
    E --> F[Base de Datos]
```

## Capas de la Arquitectura

### 1. Cliente (PC)
- Dispositivo del usuario final
- Realiza peticiones HTTP/HTTPS

### 2. Servidor Web
> [!important] Servidores Web Comunes
> - **Apache**: Servidor web de código abierto más antiguo
> - **Nginx**: Alto rendimiento, reverse proxy y load balancer
> - **HAProxy**: Load balancer de alta disponibilidad

- Escucha en puerto **443** (HTTPS)
- Maneja conexiones TLS/SSL

### 3. Frontend (App Web)
> [!info] Archivos estáticos
> El frontend consiste en archivos que se sirven directamente al navegador:
> - `.html` - Estructura de la página
> - `.css` - Estilos visuales
> - `.javascript` - Interactividad
> - `.png/.jpg` - Imágenes y recursos visuales

### 4. Backend (REST API)
> [!warning] Métodos HTTP
> La API REST expone operaciones CRUD:
> - **POST** - Crear un recurso
> - **GET** - Leer/obtener un recurso
> - **PUT** - Actualizar un recurso
> - **DELETE** - Eliminar un recurso

### 5. Base de Datos
> [!example] SGBD Comunes
> - **MySQL**: SGBD relacional de código abierto
> - **PostgreSQL**: SGBD relacional con soporte avanzado
> - Otros: MongoDB, Redis, etc.

## Conexión entre Capas

| Capa | Protocolo | Puerto |
|------|-----------|--------|
| Cliente → Servidor Web | HTTPS | 443 |
| Servidor Web → Frontend | HTTP interno | 80/8080 |
| Frontend → Backend | HTTP/REST | 8080/3000 |
| Backend → BD | TCP/SQL | 3306/5432 |

---

> [!tip] Volver
> [[Servidores - MOC|← Volver al MOC]]
