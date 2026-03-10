# ForoHub API 

ForoHub es una API REST que simula el backend de un foro de discusión. Los usuarios autenticados pueden publicar tópicos de estudio, hacer preguntas sobre cursos y gestionar sus publicaciones de forma segura.
Toda la API está protegida con JWT — sin un token válido no es posible acceder a ningún recurso. El token se obtiene haciendo login y debe enviarse en cada petición.

¿Qué puede hacer esta API?

Registrar nuevos tópicos con título, mensaje, autor y curso
Listar todos los tópicos con paginación y ordenamiento por fecha
Buscar un tópico específico por su ID
Actualizar los datos de un tópico existente
Eliminar tópicos
Autenticar usuarios y generar tokens JWT
Rechazar automáticamente peticiones sin token válido

---

## 🛠️ Tecnologías

- Java 21
- Spring Boot 3.2.5
- Spring Security + JWT (auth0 java-jwt)
- Spring Data JPA + Hibernate
- H2 (base de datos en memoria, no requiere instalación)
- Lombok
- Swagger / OpenAPI 3

---

## 🚀 Cómo correr el proyecto

No necesitas configurar ninguna base de datos. H2 corre en memoria automáticamente.

### 1. Clona o abre el proyecto en tu IDE

### 2. Corre la aplicación

```bash
./mvnw spring-boot:run
```

O desde IntelliJ IDEA: clic derecho en `ForoHubApplication.java` → **Run**.

### 3. Verifica que arrancó correctamente

En la consola debes ver:
```
>>> Usuario creado. Login: saidavaas / password
```

---

## 🔐 Credenciales

| Campo | Valor |
|---|---|
| Username | `saidavaas` |
| Password | `password` |

---

## 📡 Endpoints

### Autenticación (pública)

#### POST /login
Obtiene el token JWT.

**Body:**
```json
{
  "username": "saidavaas",
  "password": "password"
}
```

**Respuesta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

---

### Tópicos (requieren token JWT)

En todos los requests siguientes agrega el header:
```
Authorization: Bearer <token>
```

#### POST /topicos — Crear tópico
```json
{
  "titulo": "Mi primer topico",
  "mensaje": "Estoy aprendiendo Spring Boot",
  "autor": "saidavaas",
  "curso": "Java Backend"
}
```
Responde `201 Created`.

#### GET /topicos/lista — Listar tópicos
```
GET /topicos/lista?pagina=0&tamano=10&orden=DESC
```

| Parámetro | Descripción | Valores |
|---|---|---|
| `pagina` | Número de página (inicia en 0) | 0, 1, 2... |
| `tamano` | Resultados por página | 1-100 |
| `orden` | Ordenamiento por fecha de creación | `ASC`, `DESC`, `NONE` |

Responde `200 OK`.

#### GET /topicos/{id} — Buscar por ID
```
GET /topicos/1
```
Responde `200 OK` o `404 Not Found` si no existe.

#### PUT /topicos/{id} — Actualizar tópico
```json
{
  "titulo": "Titulo actualizado",
  "mensaje": "Mensaje actualizado",
  "autor": "saidavaas",
  "curso": "Java Avanzado"
}
```
Responde `200 OK`.

#### DELETE /topicos/{id} — Eliminar tópico
```
DELETE /topicos/1
```
Responde `204 No Content`.

---

## 🧪 Cómo probar con Postman

1. `POST /login` con las credenciales → copia el token de la respuesta
2. En cada request ve a **Authorization** → Type: **Bearer Token** → pega el token
3. Prueba los endpoints de `/topicos`

---

## 📖 Documentación Swagger

Una vez corriendo la app, entra a:
```
http://localhost:8080/swagger-ui/index.html
```

Para probar endpoints protegidos en Swagger:
1. Haz `POST /login` y copia el token
2. Clic en el botón **Authorize** (🔓) arriba a la derecha
3. Escribe: `Bearer <tu-token>`
4. Clic en **Authorize**

---

## 🗄️ Consola H2 (base de datos)

Puedes ver las tablas directamente en:
```
http://localhost:8080/h2-console
```

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:forohub` |
| Username | `sa` |
| Password | (vacío) |

---

## 📁 Estructura del proyecto

```
src/main/java/com/saidavaas/forohub/
├── ForoHubApplication.java       # Clase principal, crea el usuario al arrancar
├── config/
│   └── SwaggerConfig.java        # Configuración de Swagger
├── controllers/
│   ├── LoginController.java      # POST /login
│   ├── TopicoController.java     # CRUD /topicos
│   └── ManejadorExcepciones.java # Manejo global de errores
├── models/
│   ├── Topico.java               # Entidad de la tabla topico
│   ├── Usuario.java              # Entidad de la tabla usuario
│   └── dto/
│       ├── TopicoRequest.java    # Datos para crear/actualizar tópico
│       ├── UsuarioRequest.java   # Credenciales de login
│       ├── TokenResponse.java    # Respuesta con el JWT
│       └── ErrorResponse.java   # Estructura de errores
├── repositories/
│   ├── TopicoRepository.java     # Acceso a datos de tópicos
│   └── UsuarioRepository.java    # Acceso a datos de usuarios
├── securities/
│   ├── SecurityConfig.java       # Configuración de Spring Security
│   ├── FiltroAutenticacion.java  # Filtro que valida el JWT en cada request
│   └── TokenService.java        # Genera y verifica tokens JWT
├── services/
│   ├── ITopicoService.java       # Interfaz del servicio
│   ├── TopicoService.java        # Lógica de negocio de tópicos
│   └── AutenticacionService.java # Carga usuarios para Spring Security
└── utils/
    ├── OrdenTipo.java            # Enum: ASC, DESC, NONE
    └── exceptions/
        └── TopicoNoEncontradoException.java
```
