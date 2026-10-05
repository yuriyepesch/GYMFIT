GYMFIT
Sistema web para la gestión de un centro deportivo

EVIDENCIA
GA7-220501096-AA3-EV01
Codificación de módulos del software stand-alone, web y móvil

APRENDIZ
Yurianis Yepes

1. DESCRIPCIÓN DEL PROYECTO

GYMFIT es un sistema web desarrollado para apoyar la gestión de un
centro deportivo. El proyecto permite administrar información de
usuarios y realizar reservas de clases.

Para esta evidencia se desarrolló y codificó principalmente el módulo
de reservas, integrando el módulo web con el backend y la base de
datos.

2. MÓDULO DESARROLLADO

Módulo de Reservas.

El módulo permite registrar una reserva asociando un usuario con una
clase disponible.

El proceso de reserva realiza las siguientes acciones:

- Recibe el identificador del usuario.
- Recibe el identificador de la clase.
- Valida que los identificadores sean válidos.
- Asigna la fecha actual cuando no se proporciona una fecha.
- Guarda la reserva en la base de datos.
- Devuelve un mensaje indicando el resultado de la operación.

3. TECNOLOGÍAS UTILIZADAS

- Java 25
- Spring Boot 3.5.6
- Maven
- MySQL
- JDBC
- HTML
- CSS
- JavaScript
- Servlet
- JSP
- Git
- GitHub
- Visual Studio Code / GitHub Codespaces

4. ESTRUCTURA PRINCIPAL

GYMFIT/
│
├── backend/
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/gymfit/
│           │       ├── ConexionBD.java
│           │       ├── Reserva.java
│           │       ├── ReservaDAO.java
│           │       ├── Usuario.java
│           │       ├── UsuarioDAO.java
│           │       ├── GymfitApplication.java
│           │       │
│           │       ├── controller/
│           │       │   └── GymfitController.java
│           │       │
│           │       ├── servlet/
│           │       │   └── ReservaServlet.java
│           │       │
│           │       └── config/
│           │           └── CorsConfig.java
│           │
│           └── webapp/
│               └── WEB-INF/
│                   └── views/
│                       └── reserva.jsp
│
├── css/
│   └── style.css
│
├── js/
│   └── script.js
│
└── index.html

5. BACKEND

El backend fue desarrollado utilizando Spring Boot.

La clase principal es:

com.gymfit.GymfitApplication

El controlador principal es:

com.gymfit.controller.GymfitController

Este controlador expone servicios REST para realizar operaciones
relacionadas con usuarios, reservas e inicio de sesión.

6. ENDPOINTS IMPLEMENTADOS

GET /api

Permite verificar que el backend se encuentre funcionando.

GET /api/usuarios

Consulta los usuarios registrados en la base de datos.

POST /api/usuarios

Permite registrar un nuevo usuario.

PUT /api/usuarios/{id}

Permite actualizar un usuario existente.

DELETE /api/usuarios/{id}

Permite eliminar un usuario.

POST /api/reservas

Permite registrar una nueva reserva.

POST /api/login

Permite validar las credenciales de un usuario.

7. FUNCIONAMIENTO DEL MÓDULO DE RESERVAS

El endpoint utilizado para registrar reservas es:

POST /api/reservas

Los datos son enviados en formato JSON.

Ejemplo:

{
    "idUsuario": 15,
    "idClase": 1
}

El sistema valida los datos recibidos y posteriormente utiliza
ReservaDAO para guardar la información en la base de datos.

Cuando la operación se realiza correctamente, el sistema responde:

Reserva registrada correctamente

8. PRUEBAS REALIZADAS

Se realizaron pruebas utilizando solicitudes HTTP mediante curl.

Prueba de funcionamiento del backend:

curl -i http://localhost:8080/api

Respuesta esperada:

GYMFIT Backend funcionando correctamente

Consulta de usuarios:

curl -i http://localhost:8080/api/usuarios

La respuesta devuelve los usuarios registrados en la base de datos.

Registro de una reserva:

curl -i -X POST http://localhost:8080/api/reservas \
-H "Content-Type: application/json" \
-d '{"idUsuario":15,"idClase":1}'

Respuesta obtenida:

Reserva registrada correctamente

También se realizó una consulta de las reservas registradas mediante
la clase ConsultarReservas, verificando que la información fue
almacenada correctamente en la base de datos.

9. BASE DE DATOS

El proyecto utiliza MySQL como sistema de gestión de base de datos.

Entre las tablas utilizadas por el proyecto se encuentran:

- usuarios
- clases
- reservas
- entrenadores
- planes
- contactos

La conexión con la base de datos se realiza mediante JDBC.

10. SERVLET Y JSP

Como parte de la implementación web también se desarrolló un Servlet
para el módulo de reservas:

ReservaServlet.java

El Servlet utiliza la ruta:

/reservas

La interfaz de reserva se encuentra en:

WEB-INF/views/reserva.jsp

El formulario permite ingresar el ID del usuario y seleccionar la
clase que desea reservar.

11. ESTÁNDARES DE CODIFICACIÓN

El código utiliza:

- Nombres descriptivos para clases, métodos y variables.
- Organización del código por paquetes.
- Separación entre controlador, acceso a datos y entidades.
- Comentarios y documentación mediante JavaDoc.
- Validación básica de los datos recibidos.
- Uso de Maven para la gestión del proyecto y dependencias.

12. CONTROL DE VERSIONES

El proyecto utiliza Git como herramienta de control de versiones y
GitHub como repositorio remoto.

Repositorio:

https://github.com/yuriyepesch/GYMFIT

La implementación de esta evidencia fue versionada mediante Git.

Commit correspondiente a esta implementación y documentación:

f0c9c6e Documentar controlador para evidencia AA3 EV01

13. COMPILACIÓN DEL PROYECTO

El proyecto se compila mediante Maven utilizando:

mvn clean package

La compilación fue realizada correctamente obteniendo:

BUILD SUCCESS

14. CONCLUSIÓN

La implementación realizada permite demostrar la codificación y
funcionamiento del módulo de reservas del sistema GYMFIT.

El módulo integra el backend desarrollado con Spring Boot, el acceso
a la base de datos MySQL, el frontend web y los mecanismos de
versionamiento mediante Git y GitHub.

Las pruebas realizadas permitieron verificar que el backend responde
correctamente y que las reservas son almacenadas en la base de datos.