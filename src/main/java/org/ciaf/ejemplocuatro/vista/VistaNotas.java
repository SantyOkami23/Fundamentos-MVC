package org.ciaf.ejemplocuatro.vista;

import org.ciaf.ejemplocuatro.modelo.Estudiante;

import java.util.Scanner;

public class VistaNotas {
    private Scanner sc = new Scanner(System.in);

    public String pedirNombre() {
        System.out.print("Ingrese nombre del estudiante: ");
        return sc.nextLine();
    }

    public double[] pedirNotas(int cantidad) {
        double[] notas = new double[cantidad];
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Ingrese nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
        }
        return notas;
    }

    public void mostrarResultado(Estudiante e) {
        System.out.println("\nEstudiante: " + e.getNombre());
        System.out.println("Promedio: " + e.calcularPromedio());
        System.out.println(e.aprobo() ? " Aprobó" : " Reprobó");
    }
}
