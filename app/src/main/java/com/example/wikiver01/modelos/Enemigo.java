package com.example.wikiver01.modelos;

import com.google.gson.annotations.SerializedName;

// Implementa MetroidvaniaData para que el adaptador genérico pueda usarlo
public class Enemigo implements MetroidvaniaData {

    // --- Campos de la API ---

    @SerializedName("idenemigos")
    private int idenemigos;

    @SerializedName("idjuego")
    private int idjuego;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("niveldificultad")
    private int niveldificultad;

    // --- Constructores ---

    // Constructor completo (útil para pruebas o inicialización)
    public Enemigo(int idenemigos, int idjuego, String nombre, String descripcion, int niveldificultad) {
        this.idenemigos = idenemigos;
        this.idjuego = idjuego;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.niveldificultad = niveldificultad;
    }

    // Constructor vacío (Necesario para Retrofit/Gson)
    public Enemigo() {
    }

    // --- Getters y Setters ---

    // Métodos requeridos por la interfaz MetroidvaniaData
    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int getIdJuego() {
        return idjuego;
    }

    // Getters específicos de Enemigo
    public int getIdenemigos() {
        return idenemigos;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getNiveldificultad() {
        return niveldificultad;
    }

    // Setters
    public void setIdenemigos(int idenemigos) {
        this.idenemigos = idenemigos;
    }

    public void setIdjuego(int idjuego) {
        this.idjuego = idjuego;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setNiveldificultad(int niveldificultad) {
        this.niveldificultad = niveldificultad;
    }
    @Override
    public int getViewType() {
        return MetroidvaniaData.TYPE_ENEMIGO;
    }
}
