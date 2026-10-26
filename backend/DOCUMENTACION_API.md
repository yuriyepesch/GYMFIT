# GYMFIT - Documentación de servicios web

## Descripción
API REST del proyecto GYMFIT, desarrollada con Java, Spring Boot,
Maven y JDBC para la conexión con MySQL.

## Dirección base
http://localhost:8080

## Servicios

| Método | Endpoint | Descripción |
|---|---|---|
| GET | /api | Verifica el funcionamiento del backend |
| GET | /api/usuarios | Consulta los usuarios |
| POST | /api/usuarios | Registra un usuario |
| PUT | /api/usuarios/{id} | Actualiza un usuario |
| DELETE | /api/usuarios/{id} | Elimina un usuario |
| POST | /api/login | Inicia sesión |
| GET | /api/clases | Consulta las clases |
| POST | /api/reservas | Registra una reserva |
| GET | /api/planes | Consulta los planes |
| GET | /api/entrenadores | Consulta los entrenadores |

## Ejemplos

### Consultar clases
GET /api/clases

Respuesta esperada: lista JSON con el identificador, nombre, horario,
cupos e identificador del entrenador.

### Consultar planes
GET /api/planes

Respuesta esperada: lista JSON con el identificador, nombre, precio
y descripción de cada plan.

### Consultar entrenadores
GET /api/entrenadores

Respuesta esperada: lista JSON con el identificador, nombre,
especialidad y correo del entrenador.

### Registrar un usuario
POST /api/usuarios
Content-Type: application/json

Ejemplo de cuerpo:
{
  "nombre": "Usuario de prueba",
  "correo": "prueba@example.com",
  "contrasena": "CambiarEstaClave123",
  "idPlan": 1
}

El registro requiere un correo que no esté previamente registrado
y un plan válido si la base de datos exige esa relación.

### Registrar una reserva
POST /api/reservas
Content-Type: application/json

Ejemplo de cuerpo:
{
  "idUsuario": 1,
  "idClase": 1,
  "fechaReserva": "2026-10-26"
}

Los identificadores deben existir en la base de datos.

## Códigos HTTP
- 200: consulta u operación exitosa.
- 400: solicitud con datos incorrectos.
- 404: recurso no encontrado.
- 500: error interno o de conexión.

Los códigos efectivos dependen de la implementación del controlador.
Los ejemplos son ilustrativos; deben validarse con pruebas.

## Ejecución
Desde la carpeta del proyecto:
mvn -f backend/pom.xml spring-boot:run

La aplicación requiere las variables de conexión configuradas en
backend/.env. No publicar ese archivo ni sus credenciales.
