package org.ciaf.ejemplodos.modelo;

public class Certificado {
    private String nombre;
    private String cedula;

    public Certificado(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
    }

    public String getNombre() { return nombre; }
    public String getCedula() { return cedula; }
}
