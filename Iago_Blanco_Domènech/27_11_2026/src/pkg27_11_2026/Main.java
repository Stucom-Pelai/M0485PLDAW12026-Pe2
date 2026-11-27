/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg27_11_2026;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author blanc
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> equipo = new ArrayList<>();

    public static void main(String[] args) {
        for (int i = 0; i < equipo.size(); i++) {
            equipo.add("vacia");

        }
        int opcion;
        do {
            System.out.println("===== Loldle =====");
            System.out.println("===== Bienvenido a la grieta del invocador =====");
            System.out.println("1) poner personas");
            System.out.println("2) Borrar jugador");
            System.out.println("3) mostrar equipo");
            System.out.println("4) Delete champion");
            System.out.println("5) salir y borrar");
            // Validacion: volver a preguntar hasta que la opcion sea 1-12
            do {
                System.out.print("Elige una opcion (1-5): ");
                opcion = scanner.nextInt();
                scanner.nextLine(); // limpia el Enter pendiente
            } while (opcion < 1 || opcion > 5);

            switch (opcion) {
                case 1:
                    addpersons(equipo);
                    break;
                case 2:
                    borrarjugador(equipo);
                    break;
                case 3:
                    mostrarequipo(equipo);
                    break;
//                case 4:
//                    deletechampion(equipo);
//                    break;
                case 5:
                    saliryborrar(equipo);
                    break;
                default:
                    System.out.println("Opción no valida.");
            }
            System.out.println();
        } while (opcion != 5);
    }

    static int pedirPosicion(ArrayList<String> equipo) {
        if (equipo.isEmpty()) {
            System.out.println("el equipo esta vacio");
            return -1;
        }
        System.out.println("Dame la posicion (1-" + equipo.size() + ")");
        int posicion = scanner.nextInt();
        scanner.nextLine(); // limpia el Enter pendiente

        if (posicion < 1 || posicion > equipo.size()) {
            System.out.println("Posicion no valida");
            return -1;
        }
        return posicion - 1;
    }

    static boolean addpersons(ArrayList<String> equipo) {
        return false;

    }

    static void borrarjugador(ArrayList<String>equipo ) {
        boolean eliminado = false;
        System.out.println("Dame el nombre del campeon que quieres eliminar");
        String persona = scanner.nextLine();
        int indice = equipo.indexOf(equipo);
        if (indice == -1) {
            System.out.println("no existe");
            return;
        }
        equipo.remove(indice);
        System.out.println("Se ha eliminado a "+persona+" de la posicion"+(indice +1));
        eliminado = true;
    }

    static void mostrarequipo(ArrayList<String> equipo) {
        if (equipo.isEmpty()) {
            System.out.println("no hay nadie en el equipo");
            return;
        }
        boolean primero = true;
        for (int i = equipo.size() - 1; i >= 0; i--) {
            if (!equipo.get(i).equals("vacia")) {
                System.out.println(", ");
            }
            System.out.println(equipo.get(i));
            primero = false;

        }
        System.out.println();
    }

    static void saliryborrar(ArrayList<String> equipo) {
        for (int i = equipo.size() - 1; i >= 0; i--) {
            equipo.remove(i);

        }
        System.out.println("Se ha borrado todo y salimos");
    }

    private static class pedirposicion {

        public pedirposicion() {
        }
    }
}
