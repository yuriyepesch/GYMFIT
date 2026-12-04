package com.gymfit;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class ReservaTest {

    @Test
    void debeCrearReservaCorrectamente() {
        LocalDate fecha = LocalDate.of(2026, 12, 10);

        Reserva reserva = new Reserva(1, 2, 3, fecha);

        assertEquals(1, reserva.getIdReserva());
        assertEquals(2, reserva.getIdUsuario());
        assertEquals(3, reserva.getIdClase());
        assertEquals(fecha, reserva.getFechaReserva());
    }

    @Test
    void debeModificarDatosDeLaReserva() {
        Reserva reserva = new Reserva();
        LocalDate fecha = LocalDate.of(2026, 12, 15);

        reserva.setIdUsuario(5);
        reserva.setIdClase(4);
        reserva.setFechaReserva(fecha);

        assertEquals(5, reserva.getIdUsuario());
        assertEquals(4, reserva.getIdClase());
        assertEquals(fecha, reserva.getFechaReserva());
    }
}
