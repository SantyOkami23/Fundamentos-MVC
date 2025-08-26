package org.ciaf.ejemplodos.vista;

import java.util.Scanner;

public class VistaCertificado {
    private Scanner sc = new Scanner(System.in);

    public String pedirNombre() {
        System.out.print("Ingrese su nombre: ");
        return sc.nextLine();
    }

    public String pedirCedula() {
        System.out.print("Ingrese su cédula: ");
        return sc.nextLine();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
