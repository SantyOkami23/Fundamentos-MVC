package org.ciaf.ejemplotres.controlador;

import org.ciaf.ejemplotres.vista.VistaAgenda;
import org.ciaf.ejemplotres.modelo.Contacto;

import java.util.ArrayList;
import java.util.List;

public class ControladorAgenda {
    private List<Contacto> contactos = new ArrayList<>();
    private VistaAgenda vista;

    public ControladorAgenda(VistaAgenda vista) {
        this.vista = vista;
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.menu();
            switch (opcion) {
                case 1: {
                    String nombre = vista.pedirNombre();
                    String telefono = vista.pedirTelefono();
                    contactos.add(new Contacto(nombre, telefono));
                    vista.mostrarMensaje("Contacto agregado.");
                }
                case 2 : {
                    vista.mostrarMensaje("Lista de contactos:");
                    contactos.forEach(c -> System.out.println(c));
                }
            }
        } while (opcion != 3);
    }
}
