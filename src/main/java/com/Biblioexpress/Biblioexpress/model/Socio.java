package com.Bibblioexpress.Biblioexpress.model;

public abstract class Socio {
    private int id;
    private String nombre;

    public Socio(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract double aplicarBeneficio(double monto);
}