package com.example.wikiver01.modelos;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

public class Mision implements MetroidvaniaData {

    @SerializedName("idmisiones")
    private int idMisiones;

    @SerializedName("idjuego")
    private int idJuego;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("descripcion")
    private String descripcion;
    @SerializedName("estadorequisito")
    private Map<String, Object> estadoRequisito;


    public int getIdMisiones() {
        return idMisiones;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Map<String, Object> getEstadoRequisito() {
        return estadoRequisito;
    }

    public void setIdMisiones(int idMisiones) {
        this.idMisiones = idMisiones;
    }

    public void setIdJuego(int idJuego) {
        this.idJuego = idJuego;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setEstadoRequisito(Map<String, Object> estadoRequisito) {
        this.estadoRequisito = estadoRequisito;
    }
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
        return TYPE_MISION;
    }
}
