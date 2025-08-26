package org.ciaf.ejemplocuatro;

import org.ciaf.ejemplocuatro.controlador.ControladorNotas;
import org.ciaf.ejemplocuatro.vista.VistaNotas;

public class MainNotas {
    public static void main(String[] args) {
        VistaNotas vista = new VistaNotas();
        ControladorNotas controlador = new ControladorNotas(vista);
        controlador.iniciar();
    }
}
