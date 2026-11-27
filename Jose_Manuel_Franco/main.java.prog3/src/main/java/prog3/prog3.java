package main.java.prog3;

import java.util.Scanner;
import java.util.ArrayList;

public class prog3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> equipo = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            equipo.add("");
        }
        int opcion = 0;
        boolean exit = false;
        do {
            opcion = menu(equipo, scanner);
            switch (opcion) {
                case 1:
                    System.out.print("Que jugador quieres agregar a la plantilla? ");
                    String nombre = scanner.nextLine();

                    System.out.print("A que posicion quieres agregar a este jugador? ");
                    int posicion = (scanner.nextInt() - 1);
                    agregarJugador(equipo, nombre, posicion);
                    break;
                case 2:
                    System.out.println("A que posicion quieres eliminar a este jugador? ");
                    int pos = (scanner.nextInt() - 1);
                    scanner.nextLine();
                    eliminarJugador(equipo, pos);
                    break;
                case 3:
                    mostrarEquipoInverso(equipo);
                    break;
                case 4:
                    porcentajeEquipo(equipo);
                    break;
                case 5:
                    exit = true;
                    break;
                default:
                    System.out.println("Opcion no valida, elija de nuevo.");
            }
        } while (!exit);
    }

    private static int menu(ArrayList<String> equipo, Scanner scanner) {
        System.out.println("");

        System.out.println("Opcion 1 - Agregar Jugador");
        System.out.println("Opcion 2 - Eliminar Jugador");
        System.out.println("Opcion 3 - Mostrar Plantilla");
        System.out.println("Opcion 4 - Porcentaje de Equipo");
        System.out.println("Opcion 5 - Salir");
        System.out.print("Escoge una opcion: ");
        int opt = scanner.nextInt();
        scanner.nextLine();
        return opt;
    }

    private static boolean agregarJugador(ArrayList<String> equipo, String nombre, int posicion) {
        if (posicion < 0 || posicion > equipo.size()) {
            System.out.println("Posicon de plantilla no valido");
            return false;
        }
        if (!equipo.get(posicion).equalsIgnoreCase("")) {
            System.out.println("Posicion ya ocupada.");
            return false;
        }

        for (String name : equipo) {
            if (!name.equalsIgnoreCase("") && name.equalsIgnoreCase(nombre)) {
                System.out.println("El jugador que buscas agregar ya existe en la Plantilla.");
                return false;
            }
        }
        equipo.set(posicion, nombre);
        return true;
    }

    private static boolean eliminarJugador(ArrayList<String> equipo, int pos) {
        if (pos < 0 || pos > equipo.size()) {
            System.out.println("Posicon de plantilla no valido");
            return false;
        }
        if (equipo.get(pos).equalsIgnoreCase("")) {
            System.out.println("Posicion ya libre.");
            return false;
        }
        equipo.set(pos, "");
        return true;
    }

    private static void mostrarEquipoInverso(ArrayList<String> equipo) {
        System.out.println(equipo.reversed());
    }

    private static void porcentajeEquipo(ArrayList<String> equipo) {
        int counter = 0;
        for (String name : equipo) {
            if (!name.equalsIgnoreCase("")) {
                counter++; 
            }
        }
        System.out.println("El equipo esta completo al " + ((double)counter*(100/equipo.size()))+ "%");
    }
}
