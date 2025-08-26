package org.ciaf.ejemplocuatro.controlador;

import org.ciaf.ejemplocuatro.modelo.Estudiante;
import org.ciaf.ejemplocuatro.vista.VistaNotas;

public class ControladorNotas {
    private VistaNotas vista;

    public ControladorNotas(VistaNotas vista) {
        this.vista = vista;
    }

    public void iniciar() {
        String nombre = vista.pedirNombre();
        double[] notas = vista.pedirNotas(3); // por ejemplo, 3 notas
        Estudiante estudiante = new Estudiante(nombre, notas);
        vista.mostrarResultado(estudiante);
    }
}
