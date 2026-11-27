package examen_arraylist_dzf;

import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;


public class Examen_ArrayList_DZF {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        ArrayList<String> equipo = new ArrayList<>();
        int opcion = 0;
        
        iniciarEquipo(equipo);
        
        do {
            opcion = menu();
            
            switch (opcion) {
                case 1: 
                    System.out.println("Introduce nombre del jugador: ");
                    String nombre = scanner.nextLine();
                    System.out.println("Introduce la posicion del jugador (1-5): ");
                    int posicion = scanner.nextInt();
                    scanner.nextLine();
                    anadirJugador(equipo, nombre, posicion); 
                    break;
                case 2: 
                    System.out.println("Introduce la posicion del jugador (1-5): ");
                    int posicion2 = scanner.nextInt();
                    scanner.nextLine();
                    eliminarJugador(equipo, posicion2); 
                    break;
                case 3: 
                    mostrarEquipo(equipo); 
                    break;
                case 4: 
                    calcularPorcentaje(equipo); 
                    break;
                case 5: 
                    break;
            }
        } while (opcion != 5);
    }
        
    public static int menu() { 
        int opcion;

        System.out.println("===== MENU EQUIPO BALONCESTO =====");
        System.out.println("1. Anadir jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar el equipo en orden inverso");
        System.out.println("4. Calcular porcentaje");
        System.out.println("5. Salir");

        do {
            System.out.println("Elije una opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();
        } while (opcion < 1 || opcion > 5);
        return opcion; 
    }    

    private static void iniciarEquipo(ArrayList<String> equipo) {
        for (int i = 0; i < 5; i++) {
            equipo.set(i, " ");
        }
    }
    
    private static boolean anadirJugador(ArrayList<String> equipo, String nombre, int posicion) {
        
        if (posicion < 1 || posicion >= equipo.size()) {
            System.out.println("Introduce un valor valido");
        }
        
        for (int i = 0; i < equipo.size(); i++) {
            if (!equipo.get(i).equalsIgnoreCase("")) {
                System.out.println("La posicion " + posicion + " ya esta ocupada.");
                return false;
            }
        }
        equipo.set(posicion, nombre);
        System.out.println("Jugador " + nombre + " anadido en la posicion " + posicion);
        return true;
    }

    private static boolean eliminarJugador(ArrayList<String> equipo, int posicion2) {
        
        if (posicion2 < 1 || posicion2 >= equipo.size()) {
            System.out.println("Introduce un valor valido");
        }
         
        for (int i = 0; i < equipo.size(); i++) {
            if (equipo.get(i).equalsIgnoreCase("")) {
                System.out.println("La posicion " + i + " ya estaba libre.");
                return false;
            }
        }
        equipo.set(posicion2, "");
        System.out.println("Jugador eliminado. La posicion " + posicion2 + " ahora esta libre.");
        return true;
    }

    private static void mostrarEquipo(ArrayList<String> equipo) {
        for (int i = 0; i < equipo.size(); i++) {
            if (!equipo.get(i).equals("")) {
                System.out.println(equipo.get(i));
            }
        }
    }

    private static void calcularPorcentaje(ArrayList<String> equipo) {
        
    }
    
}
    

