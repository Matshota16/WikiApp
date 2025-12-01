package com.example.wikiver01.modelos;

public class info {
    private int total_juegos;
    private int total_publicaciones;

    public info(int total_juegos, int total_publicaciones) {
        this.total_juegos = total_juegos;
        this.total_publicaciones = total_publicaciones;
    }

    public info() {
    }

    public int getTotal_juegos() {
        return total_juegos;
    }

    public void setTotal_juegos(int total_juegos) {
        this.total_juegos = total_juegos;
    }

    public int getTotal_publicaciones() {
        return total_publicaciones;
    }

    public void setTotal_publicaciones(int total_publicaciones) {
        this.total_publicaciones = total_publicaciones;
    }
}
