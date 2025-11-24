package com.example.wikiver01.modelos;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

public class ItemJuego implements MetroidvaniaData {

    @SerializedName("iditems")
    private int idItems;

    @SerializedName("idjuego")
    private int idJuego;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("tipo")
    private String tipo;

    private Map<String, String> atributos;

    public ItemJuego(int idItems, int idJuego, String nombre, String tipo, Map<String, String> atributos) {
        this.idItems = idItems;
        this.idJuego = idJuego;
        this.nombre = nombre;
        this.tipo = tipo;
        this.atributos = atributos;
    }

    public ItemJuego() {}

    public int getIdItems() { return idItems; }
    public String getTipo() { return tipo; }
    public Map<String, String> getAtributos() { return atributos; }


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
        return TYPE_ITEM;
    }
}

