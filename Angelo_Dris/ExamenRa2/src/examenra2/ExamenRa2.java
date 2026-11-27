/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenra2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author nooba
 */
public class ExamenRa2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> equipob = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            equipob.add("");
        }

        int opc;

        do {

           

            opc = menu(scanner);

            switch (opc) {

                case 1:
                    System.out.println("");
                    System.out.println(" -- AGREGAR JUGADOR --");
                    System.out.println("");
                    System.out.print("Nombre jugador ");
                    String jugador = scanner.nextLine();
                    System.out.print("Posicion: ");
                    int posicion = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println(agregarJugador(equipob, jugador, posicion, scanner));
                    break;

                case 2:
                    System.out.println("");
                    System.out.println("-- ELIMINAR JUGADOR --");
                    System.out.println("");
                    System.out.print("posicion: ");
                    int posicion2 = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println(eliminarJugador(equipob, posicion2, scanner));
                    break;

                case 4:
                    System.out.println("El equipo esta completo al " + porcentajeJugadores(equipob) + "%");
                    break;
                case 3:
                    mostrarEquipo(equipob);
                    break;

                case 5:
                    salir(equipob);
                    break;

                default:
                    System.out.println("Opcion incorrecta!");
            }

        } while (opc != 5);
    }

    private static int menu(Scanner scanner) {
        System.out.println("");
        System.out.println(" -- MENU EQUIPO -- ");
        System.out.println("");
        System.out.println("1. Agregar jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar equipo (inverso)");
        System.out.println("4. Porcentaje equipo");
        System.out.println("5. Salir");
        System.out.println("");
        System.out.print("Introduce una opcion: ");
        int opc = scanner.nextInt();
        scanner.nextLine();

        return opc;
    }

    private static void salir(ArrayList<String> equipob) {

        equipob.clear();
        System.out.println(equipob);
        System.out.println("Saliendo..");

    }

    private static void mostrarEquipo(ArrayList<String> equipob) {
        System.out.println("");
        System.out.println(" -- MOSTRAR EQUIPO --");
        System.out.println("");

        System.out.print("Equipo: ");
        for (String jugador : equipob) {
            if (!jugador.equalsIgnoreCase("")) {
                System.out.print(jugador + " ,");
               
            }
        }


    }

    private static boolean agregarJugador(ArrayList<String> equipob, String jugador, int posicion, Scanner scanner) {

        while (posicion < 1 || posicion > equipob.size()) {
            System.out.println("Posicion incorrecta");
            System.out.print("Vuelve a poner una posicion correcta: ");
            posicion = scanner.nextInt();
            scanner.nextLine();
        }

        for (int i = 0; i < equipob.size(); i++) {
            if (equipob.get(posicion - 1).equalsIgnoreCase(jugador)) {
                System.out.println("La posicion " + posicion + " ya esta ocupada");
                return false;
            }

        }

        if (equipob.get(posicion - 1).equalsIgnoreCase("")) {
            equipob.set(posicion - 1, jugador);
            System.out.println("Jugador " + jugador + " se ha agregado en la posicion " + posicion);
            return true;
        }

        return false;

    }

    private static boolean eliminarJugador(ArrayList<String> equipob , int posicion2, Scanner scanner) {

        while (posicion2 < 1 || posicion2 > equipob.size()) {
            System.out.println("Posicion incorrecta");
            System.out.print("Vuelve a poner una posicion correcta: ");
            posicion2 = scanner.nextInt();
            scanner.nextLine();
        }

        if (!equipob.get(posicion2 - 1).equalsIgnoreCase("")) {
            equipob.set(posicion2 - 1, "");
            System.out.println("Jugador eliminado. La posicion " + posicion2 + " ahora esta libre");
            return true;
        }

        
        System.out.println("La posicion " + posicion2 + " ya estaba libre");
        return false;
    }
    
    private static double porcentajeJugadores(ArrayList<String> equipob) {

        int counter = 0;

        for (int i = 0; i < equipob.size(); i++) {
            if (!equipob.get(i).equalsIgnoreCase("")) {
                counter++;
            }
        }
        double total = ((double)counter * 100 / 5);
        return total;       
 
    }

}
