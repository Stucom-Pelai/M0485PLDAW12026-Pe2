/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen_ethan_rascon;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ETHAN
 */
public class Examen_Ethan_Rascon {

    static Scanner sc = new Scanner(System.in);

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList<String> baloncesto = new ArrayList<>();
        iniciarbaloncesto(baloncesto);
        int opc;

        do {
            opc = menu();
            switch (opc) {
                case 1:
                    System.out.println("Posicion del jugador: ");

                    int posicion = sc.nextInt();
                    System.out.print("Nombre del jugador: ");
                    sc.nextLine();
                    String nombre = sc.nextLine();
                    añadirjugador(baloncesto, posicion, nombre);
                    break;
                case 2:
                    System.out.println("Que posicion quieres eliminar: ");
                    int posicion2 = sc.nextInt();

                    eliminarjugador(baloncesto, posicion2);
                    break;
                case 3:
                    System.out.print("Equipo: ");
                    mostrarequipo(baloncesto);
                    break;
                case 4:
                    calcularporcentaje(baloncesto);
                    break;
                case 5:
                    baloncesto.clear();
                    System.out.println("Saliendo del programa...");
                    break;

            }

        } while (true);
    }

    private static int menu() {
        System.out.println("===== MENU =====");
        System.out.println("1) Añadir jugador");
        System.out.println("2) Eliminar jugador");
        System.out.println("3) Mostrar equipo");
        System.out.println("4) Calcular porcentaje");
        System.out.println("5) Salir");
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    private static void iniciarbaloncesto(ArrayList<String> baloncesto) {
        for (int i = 0; i < 5; i++) {
            baloncesto.add("vacio");
        }
    }

    private static boolean añadirjugador(ArrayList<String> baloncesto, int posicion, String nombre) {
        if (baloncesto.get(posicion - 1).equals("vacio")) {
            baloncesto.set(posicion - 1, nombre);
            System.out.println("Jugador " + nombre + " añadido en la posicion " + posicion);
            return true;
        } else {
            System.out.println("La posicion " + posicion + " ya esta ocupada.");
            return false;
        }
    }

    private static boolean eliminarjugador(ArrayList<String> baloncesto, int posicion2) {
        if (!baloncesto.get(posicion2 - 1).equals("")) {
            baloncesto.set(posicion2 - 1, "vacio");
            System.out.println("Jugador eliminado. La posicion " + posicion2 + " ahora esta libre");
            return true;
        } else {
            System.out.println("La posicion " + posicion2 + " ya estaba libre");
            return false;
        }
    }

    private static void mostrarequipo(ArrayList<String> baloncesto) {
        for (int i = 4; i >= 0; i--) {
            if (!baloncesto.get(i).equals("vacio")) {
                System.out.print(baloncesto.get(i) + ", ");
            }
        }
        System.out.println();

    }

    private static void calcularporcentaje(ArrayList<String> baloncesto) {
        int contador = 0;
        for (int i = 0; i < baloncesto.size(); i++) {
            if (!baloncesto.get(i).equals("vacio")) {
                contador++;

            }

        }
        double porcentaje = (100.00 / 5.00) * contador;
        System.out.println("El equipo esta completo al " + porcentaje + "%");
    }

}
