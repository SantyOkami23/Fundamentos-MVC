package org.ciaf.ejemplotres.vista;

import java.util.Scanner;

public class VistaAgenda {
    private Scanner sc = new Scanner(System.in);

    public int menu() {
        System.out.println("\nAgenda de Contactos");
        System.out.println("1. Agregar contacto");
        System.out.println("2. Listar contactos");
        System.out.println("3. Salir");
        System.out.print("Seleccione opción: ");
        return sc.nextInt();
    }

    public String pedirNombre() {
        System.out.print("Ingrese nombre: ");
        sc.nextLine(); // limpiar buffer
        return sc.nextLine();
    }

    public String pedirTelefono() {
        System.out.print("Ingrese teléfono: ");
        return sc.nextLine();
    }

    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}
