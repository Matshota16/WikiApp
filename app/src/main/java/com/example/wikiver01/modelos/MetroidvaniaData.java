package com.example.wikiver01.modelos;

public interface MetroidvaniaData {

    int TYPE_ITEM = 1;
    int TYPE_ENEMIGO = 2;
    int TYPE_ZONA = 3;
    int TYPE_MISION = 4;

    int getViewType();

    String getNombre();
    int getIdJuego();
}
