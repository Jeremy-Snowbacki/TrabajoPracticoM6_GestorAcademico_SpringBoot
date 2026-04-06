# 🎓 Gestor Académico

## Este archivo ha sido generado por la IA de Copilot

Un sistema web de gestión académica desarrollado con **Spring Boot 4.0.5**, **Spring Security**, **Spring Data JPA** y **MySQL**. Permite gestionar estudiantes y cursos con autenticación segura y una interfaz intuitiva con Bootstrap.

## 📋 Características

- ✅ **Autenticación segura** con Spring Security
- ✅ **Gestión de Estudiantes** (crear, listar, ver)
- ✅ **Gestión de Cursos** (crear, listar, ver)
- ✅ **API REST** para acceso programático
- ✅ **Interfaz web responsive** con Bootstrap 5
- ✅ **Base de datos MySQL** con JPA/Hibernate

## 🛠️ Requisitos

- **Java 25** (o compatible)
- **MySQL 8.0+**
- **Maven 3.8+**
- **Git** (opcional)

## 📦 Instalación y Configuración

### 1. Clonar o descargar el proyecto

```bash
git clone <URL_DEL_REPOSITORIO>
cd gestor-academico
```

### 2. Crear la base de datos

```bash
mysql -u root -p

CREATE DATABASE gestor_academico;
EXIT;
```

### 3. Configurar las credenciales de la base de datos

Edita el archivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/gestor_academico
spring.datasource.username=root
spring.datasource.password=19763819  # Cambia por tu contraseña
```

### 4. Compilar y ejecutar

```bash
# Compilar el proyecto
mvn clean package

# Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación estará disponible en: **http://localhost:8080**

## 🔐 Credenciales de Login

Por defecto, la aplicación tiene un usuario configurado:

- **Usuario:** `admin`
- **Contraseña:** `admin123`

## 📱 Rutas Principales

| Ruta | Descripción |
|------|-------------|
| `/login` | Página de login |
| `/` | Panel principal (lista de estudiantes y cursos) |
| `/estudiantes/nuevo` | Formulario para crear estudiante |
| `/cursos/nuevo` | Formulario para crear curso |
| `/logout` | Cerrar sesión |

## 🔌 API REST

La aplicación también expone una API REST para acceso programático:

### Estudiantes

```bash
# Obtener todos
GET /api/estudiantes

# Crear nuevo
POST /api/estudiantes
Content-Type: application/json
{
  "nombre": "Juan Pérez",
  "email": "juan@example.com"
}

# Actualizar
PUT /api/estudiantes/{id}

# Eliminar
DELETE /api/estudiantes/{id}
```

### Cursos

```bash
# Obtener todos
GET /api/cursos

# Crear nuevo
POST /api/cursos
Content-Type: application/json
{
  "nombre": "Programación en Java",
  "descripcion": "Curso avanzado de Java"
}

# Actualizar
PUT /api/cursos/{id}

# Eliminar
DELETE /api/cursos/{id}
```

## 📚 Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/campus/gestor_academico/
│   │   ├── controller/          # Controladores REST y Web
│   │   ├── model/               # Entidades JPA
│   │   ├── repository/          # Interfaces de acceso a datos
│   │   ├── service/             # Lógica de negocio
│   │   ├── config/              # Configuración (Security, MVC)
│   │   └── GestorAcademicoApplication.java
│   ├── resources/
│   │   └── application.properties
│   └── webapp/
│       └── WEB-INF/jsp/         # Vistas JSP
├── test/                        # Tests
└── pom.xml                      # Dependencias Maven
```

## 🔑 Configuración de Seguridad

- **CSRF:** Deshabilitado para simplificar
- **Login:** Formulario web (`/login`)
- **Logout:** Disponible desde el panel principal
- **Rutas públicas:** `/login`, `/logout`, `/`
- **Rutas protegidas:** `/api/**`, `/estudiantes/**`, `/cursos/**`

## 🚀 Ejemplo de Uso

1. Abre el navegador en `http://localhost:8080`
2. Serás redirigido a `/login`
3. Ingresa con: `admin` / `admin123`
4. Verás el panel con listas de estudiantes y cursos
5. Usa los botones "+ Agregar Estudiante" y "+ Agregar Curso" para crear nuevos registros
6. Los datos se guardan en la base de datos MySQL

## 🛠️ Desarrollo

### Ver logs de desarrollo

```bash
mvn spring-boot:run -X
```

### Ejecutar tests

```bash
mvn test
```

### Limpiar compilación

```bash
mvn clean
```

## 📝 Notas

- Las imágenes de emojis se mostrarán correctamente gracias al encoding UTF-8
- Bootstrap 5 proporciona una interfaz responsive y moderna
- La API REST requiere autenticación básica o sesión de formulario

## 🐛 Solución de Problemas

### Problema: "Esta página no funciona en este momento"

**Solución:** Elimina la carpeta `target/` y recompila:
```bash
rm -rf target/
mvn clean package
```

### Problema: "Conexión rechazada a MySQL"

**Solución:** Asegúrate que:
- MySQL está corriendo: `mysql -u root -p`
- La base de datos existe: `SHOW DATABASES;`
- Las credenciales en `application.properties` son correctas

### Problema: Emojis o acentos se ven mal

**Solución:** Los JSP ya tienen UTF-8 configurado. Si aún así hay problemas, verifica el encoding del navegador.

## 📄 Licencia

Este proyecto es de fines educativos.

---

**Creado:** Abril 2026  
**Versión:** 1.0.0
