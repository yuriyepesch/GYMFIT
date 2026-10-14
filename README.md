# GYMFIT - Sistema web para gestión de gimnasio

## 1. Descripción del proyecto

GYMFIT es una aplicación web desarrollada como proyecto formativo
del SENA para presentar los servicios de un centro deportivo y
facilitar el registro de usuarios, el inicio de sesión y la reserva
de clases.

## 2. Tecnologías utilizadas

- HTML5 para la estructura de la interfaz.
- CSS3 para los estilos visuales.
- JavaScript para las interacciones y validaciones.
- Java y Spring Boot para el backend.
- Maven para la gestión y compilación del proyecto.
- MySQL como sistema de base de datos.

## 3. Funcionalidades implementadas

- Página principal y navegación por secciones.
- Consulta visual de clases, planes y entrenadores.
- Formulario de registro de usuarios.
- Inicio de sesión conectado con el backend.
- Reserva de clases conectada con el backend.
- Formulario de contacto con validación.
- Mensajes de confirmación para las operaciones.

## 4. Estructura del proyecto

- `index.html`: página principal.
- `css/style.css`: estilos de la interfaz.
- `js/script.js`: funcionalidades del front-end.
- `backend/pom.xml`: configuración Maven.
- `backend/src/`: código fuente del backend Java.
- `ENLACE_REPOSITORIO.txt`: dirección del repositorio remoto.

## 5. Requisitos

- Java 25.
- Maven.
- Acceso a la base de datos MySQL configurada para el proyecto.
- Navegador web moderno.

## 6. Ejecución

### Backend

Desde la carpeta `backend`, ejecutar:

`mvn spring-boot:run`

El servicio utiliza el puerto 8080, según la configuración del entorno.

### Front-end

Desde la carpeta raíz del proyecto, ejecutar:

`python3 -m http.server 5500`

Abrir el puerto 5500 en el navegador de Codespaces.

El backend debe estar activo y correctamente configurado para que
el registro, el inicio de sesión y las reservas puedan funcionar.

## 7. Pruebas realizadas

Durante la verificación del proyecto se comprobó la visualización
de la página principal, el inicio de sesión y el registro exitoso
de una reserva de clase.

## 8. Repositorio

https://github.com/yuriyepesch/GYMFIT

## 9. Evidencia formativa

GA7-220501096-AA4-EV03
Componente front-end del proyecto formativo y proyectos de clase.
