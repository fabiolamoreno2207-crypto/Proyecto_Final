# Proyecto Final - Diplomado Java

**UNAM - Spring Security**

Fabiola Moreno Cruz

Proyecto como aplicación Spring Boot enfocada en seguridad
Nombre del sistema: Siatema para el control de tickets para un Centro de Servicio

La aplicación web es un sistema para llevar un control de los tickets de servicio que se generan 
cuando un cliente solicita una reparación de sus productos en un centro de reparaciones 
(en este caso los productos son bocinas).
La aplicación incluye un control del inventario de refacciones o productos de reemplazo utilizados
en los servicios. El sistema permite registrar, administrar y dar seguimiento a cada solicitud, 
vinculando clientes, productos y refacciones utilizadas en el proceso de reparación.

## 📁 Estructura de Carpetas

```
Proyecto_Final/
│
├── .mvn/                                          # Maven wrapper configuration
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── edu/unam/practica_uno/
│   │   │       │
│   │   │       ├── PracticaUnoApplication.java    # Clase principal de Spring Boot
│   │   │       │
│   │   │       ├── auth/                          # Módulo de Autenticación
│   │   │       │   ├── controller/                # Controladores REST de autenticación
│   │   │       │   ├── dto/                       # Data Transfer Objects (DTO)
│   │   │       │   ├── exception/                 # Excepciones personalizadas
│   │   │       │   ├── model/                     # Entidades JPA
│   │   │       │   ├── repository/                # Interfaces de repositorio (DAO)
│   │   │       │   └── service/                   # Lógica de negocio
│   │   │       │
│   │   │       ├── security/                      # Módulo de Configuración de Seguridad
│   │   │       │   ├── SecurityConfiguration.java # Configuración de Spring Security
│   │   │       │   ├── dto/                       # DTOs de seguridad
│   │   │       │   ├── jwt/                       # Utilidades JWT y manejo de tokens
│   │   │       │   ├── logout/                    # Lógica de cierre de sesión
│   │   │       │   ├── model/                     # Modelos de seguridad
│   │   │       │   ├── request/                   # Objetos de solicitud de autenticación
│   │   │       │   └── service/                   # Servicios de seguridad
│   │   │       │
│   │   │       └── system/                        # Módulo de Sistema Principal
│   │   │           ├── controller/                # Controladores REST del sistema
│   │   │           ├── exception/                 # Excepciones del sistema
│   │   │           ├── mapping/                   # Mapeos de entidades (DTO mappers)
│   │   │           ├── model/                     # Entidades del dominio
│   │   │           ├── repository/                # Repositorios de datos
│   │   │           ├── service/                   # Servicios de lógica de negocio
│   │   │           └── util/                      # Utilidades y helpers
│   │   │
│   │   └── resources/
│   │       ├── application.properties             # Configuración de la aplicación
│   │       ├── data.sql                           # Scripts de datos iniciales
│   │       ├── detalleproducto/                   # Archivos para generación de detalles
│   │       ├── static/                            # Archivos estáticos (CSS, JS, imágenes)
│   │       └── templates/                         # Plantillas HTML (Thymeleaf)
│   │
│   └── test/                                      # Pruebas unitarias y de integración
│
├── mvnw                                           # Maven Wrapper (Linux/Mac)
├── mvnw.cmd                                       # Maven Wrapper (Windows)
├── pom.xml                                        # Archivo de configuración Maven
├── .gitattributes                                 # Configuración de atributos Git
├── .gitignore                                     # Archivos ignorados por Git
└── readme.md                                      # Este archivo


```
## Descripción de Módulos Clave:

auth/ - Módulo de autenticación con controladores, servicios y repositorios
security/ - Configuración de Spring Security y manejo de JWT
system/ - Lógica de negocio para gestión de productos y órdenes

## 📦 Descripción de Módulos

### **auth/** - Módulo de Autenticación
Responsable de gestionar el registro, inicio de sesión y validación de usuarios.

- **controller/** - Endpoints REST para autenticación
- **dto/** - Objetos de transferencia de datos (login, registro, respuestas)
- **exception/** - Excepciones personalizadas de autenticación
- **model/** - Entidad `User` y modelos relacionados
- **repository/** - Acceso a datos de usuarios
- **service/** - Lógica de negocio de autenticación

### **security/** - Módulo de Seguridad
Configuración centralizada de Spring Security, JWT y control de acceso.

- **SecurityConfiguration.java** - Configuración de filtros, autorización y autenticación
- **dto/** - DTOs de seguridad (Claims, tokens)
- **jwt/** - Generación, validación y procesamiento de tokens JWT
- **logout/** - Manejadores de logout y limpieza de sesiones
- **model/** - Modelos de seguridad (Roles, Authorities)
- **request/** - Objetos de solicitud de autenticación
- **service/** - Servicios de seguridad (UserDetailsService, TokenService)

### **system/** - Módulo Principal del Sistema
Gestión de productos, órdenes y funcionalidades principales del negocio.

- **controller/** - Endpoints REST para productos y órdenes
- **exception/** - Excepciones del negocio
- **mapping/** - Conversión entre entidades y DTOs
- **model/** - Entidades JPA (Producto, Orden, Cliente, etc.)
- **repository/** - Interfaces de acceso a datos
- **service/** - Servicios de lógica de negocio
- **util/** - Funciones auxiliares (generadores, validadores, etc.)

## 🗂️ Archivos de Recursos

### **resources/**
- **application.properties** - Configuración de base de datos, puerto, JWT, mail
- **data.sql** - Scripts SQL para insertar datos iniciales
- **detalleproducto/** - Archivos para generación de reportes de productos
- **static/** - Assets estáticos (CSS, JavaScript, imágenes)
- **templates/** - Vistas HTML procesadas por Thymeleaf

## 🛠️ Archivos de Configuración

| Archivo | Descripción |
|---------|-------------|
| **pom.xml** | Configuración de Maven - dependencias del proyecto |
| **mvnw / mvnw.cmd** | Maven Wrapper para ejecutar sin instalar Maven |
| **.gitignore** | Archivos ignorados por control de versión |
| **.gitattributes** | Configuración de atributos Git |

## 🚀 Patrones de Arquitectura

El proyecto sigue una **arquitectura en capas** estándar:

```
┌─────────────────────────────────┐
│      Capa de Presentación       │  (Controllers)
├─────────────────────────────────┤
│      Capa de Negocio            │  (Services)
├─────────────────────────────────┤
│      Capa de Persistencia       │  (Repositories)
├─────────────────────────────────┤
│      Base de Datos (MariaDB)    │
└─────────────────────────────────┘
```

## 📝 Convenciones de Nombres

- **Controllers** - Sufijo `Controller` (ej: `UserController.java`)
- **Services** - Sufijo `Service` (ej: `AuthService.java`)
- **Repositories** - Sufijo `Repository` (ej: `UserRepository.java`)
- **Models/Entities** - Nombres singulares (ej: `User.java`, `Product.java`)
- **DTOs** - Sufijo `Dto` (ej: `LoginRequest.java`, `UserResponse.java`)
- **Exceptions** - Sufijo `Exception` (ej: `InvalidTokenException.java`)

## 🔑 Tecnologías y Dependencias

- **Java 17**
- **Spring Boot 3.5.10**
- **Spring Security 6**
- **Spring Data JPA**
- **Thymeleaf** - Motor de plantillas
- **JWT (jjwt)** - Autenticación basada en tokens
- **MariaDB** - Base de datos
- **Lombok** - Reducción de boilerplate
- **OpenPDF** - Generación de PDFs
- **Spring Mail** - Envío de correos


## Flujo de utilización del proyecto (Manual de uso)
**Inicio de sesión
    -El usuario accede a la ruta /login.
    -Ingresa sus credenciales (usuario y contraseña).
    -El sistema valida con Spring Security + JWT y redirige al menú principal según su rol.

**Menú principal
Desde aquí se puede navegar a los módulos:
-Clientes
-Usuarios 
-Productos 
-Tickets 
-Reportes

**Gestión de Clientes
Menú → Clientes → Lista de clientes.
Se pueden crear, modificar, eliminar registros.
Opción de generar reporte PDF desde /clientes/clientes-pdf.

**Gestión de Usuarios
Menú → Usuarios → Lista de usuarios.
Se pueden crear, modificar, eliminar usuarios.
Opción de generar reporte PDF desde /usuarios/usuarios-pdf.

**Gestión de Productos y Partes
Menú → Productos/Partes → Alta producto/parte.
Se pueden administrar inventarios y asociarlos a tickets de servicio.

**Gestión de Tickets
Menú → Tickets → Alta ticket.
Se registra un ticket asociado a un cliente y producto.
Se puede consultar el estado del ticket y actualizarlo.

**Reportes centralizados
Menú → Reportes.
Seleccionar tipo de reporte (Usuarios o Clientes).
El sistema genera el reporte correspondiente y lo abre en el navegador.


