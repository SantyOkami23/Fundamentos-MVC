package org.ciaf.ejemplouno.vista;

import java.util.Scanner;

public class VistaUsuario {
    private Scanner sc = new Scanner(System.in);

    public String pedirNombre() {
        System.out.print("Ingrese su nombre: ");
        return sc.nextLine();
    }

    public String pedirCorreo() {
        System.out.print("Ingrese su correo: ");
        return sc.nextLine();
    }

    public void mostrarUsuario(String nombre, String correo) {
        System.out.println("Usuario registrado: " + nombre + " - " + correo);
    }
}
