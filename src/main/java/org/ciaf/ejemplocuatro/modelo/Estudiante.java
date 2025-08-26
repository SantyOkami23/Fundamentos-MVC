package org.ciaf.ejemplocuatro.modelo;

public class Estudiante {
    private String nombre;
    private double[] notas;

    public Estudiante(String nombre, double[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    public String getNombre() { return nombre; }
    public double[] getNotas() { return notas; }

    public double calcularPromedio() {
        double suma = 0;
        for (double n : notas) suma += n;
        return suma / notas.length;
    }

    public boolean aprobo() {
        return calcularPromedio() >= 3.0;
    }
}
