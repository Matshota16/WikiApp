package com.example.wikiver01.modelos;

public class Comentario {

    private int idcomentario;
    private int idusuario;
    private int idpublicacion;
    private String contenidoc;
    private String fechadepublicacionc;
    private String fechadeactualizacionc;
    private int numerodelikes;
    private String nombre;

    public Comentario() {
    }

    public Comentario(int idcomentario, String nombre, int numerodelikes, String fechadeactualizacionc, String fechadepublicacionc, String contenidoc, int idpublicacion, int idusuario) {
        this.idcomentario = idcomentario;
        this.nombre = nombre;
        this.numerodelikes = numerodelikes;
        this.fechadeactualizacionc = fechadeactualizacionc;
        this.fechadepublicacionc = fechadepublicacionc;
        this.contenidoc = contenidoc;
        this.idpublicacion = idpublicacion;
        this.idusuario = idusuario;
    }

    public int getIdcomentario() {
        return idcomentario;
    }

    public void setIdcomentario(int idcomentario) {
        this.idcomentario = idcomentario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumerodelikes() {
        return numerodelikes;
    }

    public void setNumerodelikes(int numerodelikes) {
        this.numerodelikes = numerodelikes;
    }

    public String getFechadeactualizacionc() {
        return fechadeactualizacionc;
    }

    public void setFechadeactualizacionc(String fechadeactualizacionc) {
        this.fechadeactualizacionc = fechadeactualizacionc;
    }

    public String getFechadepublicacionc() {
        return fechadepublicacionc;
    }

    public void setFechadepublicacionc(String fechadepublicacionc) {
        this.fechadepublicacionc = fechadepublicacionc;
    }

    public String getContenidoc() {
        return contenidoc;
    }

    public void setContenidoc(String contenidoc) {
        this.contenidoc = contenidoc;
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
}
