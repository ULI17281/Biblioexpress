package com.Bibblioexpress.Biblioexpress.model;

public class SocioRegular extends Socio {

    public SocioRegular(int id, String nombre) {
        super(id, nombre);
    }

    @Override
    public double aplicarBeneficio(double monto) {
        return monto;
    }
}