package com.example.wikiver01.modelos;

import com.google.gson.annotations.SerializedName;

public class Zonas implements MetroidvaniaData {

    @SerializedName("idzonas")
    private int idZonas;

    @SerializedName("idjuego")
    private int idJuego;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("descripcion")
    private String descripcion;

    public int getIdZonas() { return idZonas; }
    public String getDescripcion() { return descripcion; }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public int getIdJuego() {
        return idJuego;
    }

    @Override
    public int getViewType() {
        return TYPE_ZONA;
    }
}
