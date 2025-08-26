package org.ciaf.ejemplodos;

import org.ciaf.ejemplodos.controlador.ControladorCertificado;
import org.ciaf.ejemplodos.modelo.Certificado;
import org.ciaf.ejemplodos.vista.VistaCertificado;

public class Main {
    public static void main(String[] args) {
        VistaCertificado vista = new VistaCertificado();

        String nombre = vista.pedirNombre();
        String cedula = vista.pedirCedula();

        Certificado modelo = new Certificado(nombre, cedula);
        ControladorCertificado controlador = new ControladorCertificado(modelo, vista);

        controlador.generarCertificado();
    }
}
