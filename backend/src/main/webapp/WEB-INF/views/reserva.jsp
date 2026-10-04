<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">

    <title>GYMFIT - Reservar Clase</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 40px;
        }

        .contenedor {
            max-width: 500px;
            margin: auto;
        }

        input,
        select,
        button {
            width: 100%;
            padding: 10px;
            margin-top: 8px;
            margin-bottom: 15px;
            box-sizing: border-box;
        }

        button {
            cursor: pointer;
        }
    </style>
</head>

<body>

<div class="contenedor">

    <h1>GYMFIT</h1>

    <h2>Reservar una clase</h2>

    <form action="${pageContext.request.contextPath}/reservas"
          method="post">

        <label for="idUsuario">
            ID del usuario
        </label>

        <input
            type="number"
            id="idUsuario"
            name="idUsuario"
            required
            min="1"
        >

        <label for="idClase">
            Clase
        </label>

        <select id="idClase" name="idClase" required>

            <option value="1">CrossFit</option>

            <option value="2">Spinning</option>

            <option value="3">Yoga</option>

        </select>

        <button type="submit">
            Registrar reserva
        </button>

    </form>

</div>

</body>

</html>