package org.ciaf.ejemplouno.controlador;

import org.ciaf.ejemplouno.modelo.Usuario;
import org.ciaf.ejemplouno.vista.VistaUsuario;

public class ControladorUsuario {
    private Usuario modelo;
    private VistaUsuario vista;

    public ControladorUsuario(Usuario modelo, VistaUsuario vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void registrarUsuario() {
        String nombre = vista.pedirNombre();
        String correo = vista.pedirCorreo();
        modelo.setNombre(nombre);
        modelo.setCorreo(correo);
        vista.mostrarUsuario(modelo.getNombre(), modelo.getCorreo());
    }
}
