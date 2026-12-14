package com.Biblioexpress.Biblioexpress.dto;

public class OperacionResponse {
    private boolean ok;
    private String mensaje;
    private double multaFinal;

    public OperacionResponse(boolean ok, String mensaje, double multaFinal) {
        this.ok = ok;
        this.mensaje = mensaje;
        this.multaFinal = multaFinal;
    }

    public boolean isOk() {
        return ok;
    }

    public String getMensaje() {
        return mensaje;
    }

    public double getMultaFinal() {
        return multaFinal;
    }
}