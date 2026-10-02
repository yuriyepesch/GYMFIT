package com.gymfit;

import java.time.LocalDate;

public class Reserva {

    private int idReserva;
    private int idUsuario;
    private int idClase;
    private LocalDate fechaReserva;

    public Reserva() {
    }

    public Reserva(int idReserva, int idUsuario, int idClase, LocalDate fechaReserva) {
        this.idReserva = idReserva;
        this.idUsuario = idUsuario;
        this.idClase = idClase;
        this.fechaReserva = fechaReserva;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdClase() {
        return idClase;
    }

    public void setIdClase(int idClase) {
        this.idClase = idClase;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDate fechaReserva) {
        this.fechaReserva = fechaReserva;
    }
}