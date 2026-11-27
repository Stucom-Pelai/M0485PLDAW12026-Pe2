package examen_ra2_gm;

import java.util.ArrayList;
import java.util.Scanner;

public class Examen_RA2_GM {

    static Scanner sc = new Scanner(System.in);
    static final int MAX = 5;

    public static void main(String[] args) {
        ArrayList<String> equipo = new ArrayList<>();
        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    añadir(equipo);
                    break;
                case 2:
                    quitar(equipo);
                    break;
                case 3:
                    Mostrar_inverso(equipo);
                    break;
                case 4:
                    double porcentaje = equipo.size() * 100 / MAX;
                    System.out.println("El equipo esta completo al: " + porcentaje);
                    break;
                case 5:
                    equipo.clear();
                    System.out.println("Adios");
            }
        } while (opc != 5);
    }

    public static int menu() {
        int opcion;
        do {
            System.out.println();
            System.out.println("===== Equipo =====");
            System.out.println("1. Añadir jugador");
            System.out.println("2. Eliminar jugador");
            System.out.println("3. Mostrar equipo en orden inverso");
            System.out.println("4. calcular porcentaje equipo completo");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");
            while (!sc.hasNextInt()) {
                sc.next();
                System.out.print("Opcion no valida. Elige una opcion: ");
            }
            opcion = sc.nextInt();
            if (opcion < 1 || opcion > 5) {
                System.out.println("Opcion no valida.");
            }
        } while (opcion < 1 || opcion > 5);
        return opcion;
    }

    public static void añadir(ArrayList<String> equipo) {
        String player;
        int posicion;
        if (equipo.size() >= MAX) {
            System.out.println("El equipo esta completo:");
        } else {

            do {
                System.out.print("Introduce un jugador: ");
                player = sc.nextLine();
            } while (!sc.hasNextLine());
            sc.next();
            System.out.print("Introduce su posicion (1-5): ");
            posicion = sc.nextInt();
            if (player == "") {
                System.out.println("Introduzca un nombre valido");
            }
            while (player != "");
            equipo.add(player);
            System.out.println("Añadido: " + player);
        }
    }

    public static void quitar(ArrayList<String> equipo) {
        int numero;
        if (equipo.isEmpty()) {
            System.out.println("El equipo esta vacio");
            return;
        }
        System.out.println("Que jugador quieres eliminar? (1-5)");
        numero = sc.nextInt();
        String valor = equipo.remove(equipo.size() - numero);
        System.out.println("Eliminado: " + valor);
    }

    public static void Mostrar_inverso(ArrayList<String> equipo) {
        if (equipo.isEmpty()) {
            System.out.println("Equipo vacio");
        } else {
            System.out.println("Equipo en orden inverso: " + equipo.get(4) + ", " + equipo.get(3) + ", " + equipo.get(2) + ", " + equipo.get(1) + ", " + equipo.get(0));
        }
    }
}
