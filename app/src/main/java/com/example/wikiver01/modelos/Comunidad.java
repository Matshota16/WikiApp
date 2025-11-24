package com.example.wikiver01.modelos;

public class Comunidad {
    private String nombrejuego;
    private int idcomunidad;
    private int idjuego;
    private int numerodeusuarios;
    private int numerodepublicaciones;

    public Comunidad(String nombrejuego, int idcomunidad, int idjuego, int numerodeusuarios, int numerodepublicaciones) {
        this.nombrejuego = nombrejuego;
        this.idcomunidad = idcomunidad;
        this.idjuego = idjuego;
        this.numerodeusuarios = numerodeusuarios;
        this.numerodepublicaciones = numerodepublicaciones;
    }

    public String getNombrejuego() {
        return nombrejuego;
    }

    public void setNombrejuego(String nombrejuego) {
        this.nombrejuego = nombrejuego;
    }

    public int getIdcomunidad() {
        return idcomunidad;
    }

    public void setIdcomunidad(int idcomunidad) {
        this.idcomunidad = idcomunidad;
    }

    public int getIdjuego() {
        return idjuego;
    }

    public void setIdjuego(int idjuego) {
        this.idjuego = idjuego;
    }

    public int getNumerodeusuarios() {
        return numerodeusuarios;
    }

    public void setNumerodeusuarios(int numerodeusuarios) {
        this.numerodeusuarios = numerodeusuarios;
    }

    public int getNumerodepublicaciones() {
        return numerodepublicaciones;
    }

    public void setNumerodepublicaciones(int numerodepublicaciones) {
        this.numerodepublicaciones = numerodepublicaciones;
    }
}
