/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pe2.métodes;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author iker
 */
public class Pe2Métodes {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        ArrayList<String> equipo = new ArrayList<>();
        rellenar(equipo);
        int opc;
        do {

            opc = menu();
            switch (opc) {
                case 1:
                    add(equipo);
                    break;
                case 2:
                    delete(equipo);
                    break;
                case 3:
                    show(equipo);
                    break;
                case 4:
                    calculate(equipo);
                    break;
                case 5:
                    exit(equipo);
                    System.out.println("Hasta la proxima :)");
                    break;
                default:
                    System.out.println("Te has equivocado de opcion elige una entre (1-5)");
            }

        } while (opc != 5);

    }

    public static int menu() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("---Equipo de Baloncesto---");
        System.out.println("Vienvenido al equipo");
        System.out.println("Añadir jugador (1)");
        System.out.println("Eliminar jugador (2)");
        System.out.println("Mostrar el equipo (3)");
        System.out.println("Calcular el porcentaje del equipo(4)");
        System.out.println("Exit (5)");
        System.out.print("Elige una opcion (1-5): ");
        int option = scanner.nextInt();

        return option;

    }

    public static void rellenar(ArrayList<String> equipo) {

        for (int i = 0; i < 5; i++) {
            equipo.add("");
        }

    }

    public static boolean add(ArrayList<String> equipo) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce el nombre del jugador que quieres añadir:");
        String nombre = scanner.nextLine();
        System.out.println("Introduce la posicion del jugador que quieras añadir:");
        int opcion = scanner.nextInt();
        int posicion = opcion - 1;

        if (equipo.get(posicion).contentEquals(nombre)) {
            System.out.println("La posicion " + opcion + " ya esta ocupada.");
            return false;
        }
        
        
        if (!equipo.get(posicion).contentEquals(nombre)) {
            equipo.set(posicion, nombre);
            System.out.println("Jugador " + nombre + " añadido en la posicion " + opcion);
            return true;
        } 
        return true;
    }

    public static boolean delete(ArrayList<String> equipo) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce la posicion del jugador que quieras eliminar:");
        int opcion = scanner.nextInt();
        int posicion = opcion - 1;
        if (!equipo.get(posicion).contentEquals("")) {
            equipo.set(posicion, "");
            System.out.println("Jugador eliminado.La posición " + opcion + " ahora está libre.");
            return true;
        } else {
            System.out.println("La posición " + opcion + " ya estaba libre.");
            return false;
        }

    }

    public static void show(ArrayList<String> equipo) {

        for (String string : equipo) {
            if (!string.equalsIgnoreCase("") ) {
                System.out.print(string + ", ");
            }
        }

        System.out.println("");

    }

    public static void calculate(ArrayList<String> equipo) {
        
        int count=0;
        
        for (int i = 0; i < equipo.size(); i++) {
            if (!equipo.get(i).contentEquals("")) {
                count++;
            }
        }
        
    }

    public static void exit(ArrayList<String> equipo) {
        equipo.clear();
    }

}
