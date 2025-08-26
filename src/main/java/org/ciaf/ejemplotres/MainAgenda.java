package org.ciaf.ejemplotres;

import org.ciaf.ejemplotres.controlador.ControladorAgenda;
import org.ciaf.ejemplotres.vista.VistaAgenda;

public class MainAgenda {
    public static void main(String[] args) {
        VistaAgenda vista = new VistaAgenda();
        ControladorAgenda controlador = new ControladorAgenda(vista);
        controlador.iniciar();
    }
}
