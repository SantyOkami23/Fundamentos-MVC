package org.ciaf.ejemplouno;

import org.ciaf.ejemplouno.controlador.ControladorUsuario;
import org.ciaf.ejemplouno.modelo.Usuario;
import org.ciaf.ejemplouno.vista.VistaUsuario;

public class Main {
    public static void main(String[] args) {
        Usuario modelo = new Usuario("", "");
        VistaUsuario vista = new VistaUsuario();
        ControladorUsuario controlador = new ControladorUsuario(modelo, vista);

        controlador.registrarUsuario();
    }
}
