package com.example.wikiver01.modelos;

import com.google.gson.annotations.SerializedName;

public class Publicacion {
    private int idpublicacion;
    private int idusuario;
    private int idcomunidad;
    private String titulop;
    private String contenidop;

    private String fechadepublicacionp;
    private String fechadeactualizacionp;
    private int numerodelikes;
    private String nombre;
    public int numerodecomentarios;

    public int getNumerodecomentarios() {
        return numerodecomentarios;
    }

    public void setNumerodecomentarios(int numerodecomentarios) {
        this.numerodecomentarios = numerodecomentarios;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdpublicacion() {
        return idpublicacion;
    }

    public void setIdpublicacion(int idpublicacion) {
        this.idpublicacion = idpublicacion;
    }

    public int getIdusuario() {
        return idusuario;
    }

    public void setIdusuario(int idusuario) {
        this.idusuario = idusuario;
    }

    public String getTitulop() {
        return titulop;
    }

    public void setTitulop(String titulop) {
        this.titulop = titulop;
    }

    public int getIdcomunidad() {
        return idcomunidad;
    }

    public void setIdcomunidad(int idcomunidad) {
        this.idcomunidad = idcomunidad;
    }

    public String getContenidop() {
        return contenidop;
    }

    public void setContenidop(String contenidop) {
        this.contenidop = contenidop;
    }

    public String getFechadepublicacionp() {
        return fechadepublicacionp;
    }

    public void setFechadepublicacionp(String fechadepublicacionp) {
        this.fechadepublicacionp = fechadepublicacionp;
    }

    public String getFechadeactualizacionp() {
        return fechadeactualizacionp;
    }

    public void setFechadeactualizacionp(String fechadeactualizacionp) {
        this.fechadeactualizacionp = fechadeactualizacionp;
    }

    public int getNumerodelikes() {
        return numerodelikes;
    }

    public void setNumerodelikes(int numerodelikes) {
        this.numerodelikes = numerodelikes;
    }
}
