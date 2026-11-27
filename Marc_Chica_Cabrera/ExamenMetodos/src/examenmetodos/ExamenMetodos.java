package examenmetodos;

import java.util.ArrayList;
import java.util.Scanner;

public class ExamenMetodos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> Equipobasket = new ArrayList<>();
        int opcion = 0;
        iniciarEquipobasket(Equipobasket);
        boolean exit = false;
        do {
            opcion = menu();
            switch (opcion) {
                case 1:
                    AnadirJugador(Equipobasket);
                    break;
                case 2:
                    EliminarJugador(Equipobasket);
                    break;
                case 3:
                    MostrarEquipoInverso(Equipobasket);
                    break;
                case 4:
                    CalculasPorcentajeEquipoCompleto(Equipobasket);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    exit = true;
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (!exit);
        System.out.println();
    }

    private static void iniciarEquipobasket(ArrayList<String> Equipobasket) {
        String vacia = null;
        Equipobasket.clear();
        for (int i = 0; i < 6; i++) {
            Equipobasket.add(vacia);
        }
    }

    private static int menu() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- EquipoBaket ---");
        System.out.println("1. AnadirJugador ");
        System.out.println("2. EliminarJugador ");
        System.out.println("3. MostrarEquipoInverso ");
        System.out.println("4. CalculasPorcentajeEquipoCompleto ");
        System.out.println("5. SalirDelPrograma ");
        System.out.print("Escoge una opcion: ");

        int opt = scanner.nextInt();
        return opt;
    }

    private static void AnadirJugador(ArrayList<String> Equipobasket) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" Introduce la posicion (0 al " + (Equipobasket.size() - 1) + "): ");
        int pos = scanner.nextInt();
        scanner.nextLine();

        if (pos < 0 || pos >= Equipobasket.size()) {
            System.out.println(" Posicion fuera de rango. ");
            return;
        }
        if (Equipobasket.get(pos) != null) {
            System.out.println("Aviso: La posicion ya esta ocupada por " + Equipobasket.get(pos));
            return;
        }

        System.out.print("Introduce el nombre del jugador: ");
        String nuevo = scanner.nextLine();

        for (int i = 0; i < Equipobasket.size(); i++) {
            if (nuevo.equals(Equipobasket.get(i))) {
                System.out.println(" La posicion. " + pos + " ya esta ocupada ");
                return;
            }
        }
        Equipobasket.set(pos, nuevo);
        System.out.println(" Jugador " + Equipobasket.get(pos) + " anadido en la posicion " + pos);
    }

    private static void EliminarJugador(ArrayList<String> Equipobasket) {
     Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce la posicion a eliminar (0 al " + (Equipobasket.size() - 1) + "): ");
        int pos = scanner.nextInt();

        if (pos < 0 || pos >= Equipobasket.size()) {
            System.out.println("Posicion fuera de rango.");
            return;
        }

        if (Equipobasket.get(pos) == null) {
            System.out.println("La posicion " + pos + "ya estaba libre.");
        } else {
            System.out.println("Jugador eliminado. La posicion " + pos + " ahora esta libre");
            Equipobasket.set(pos, null);
        }
    }
    

    private static void MostrarEquipoInverso(ArrayList<String> Equipobasket) {
        System.out.println(" __");
        if (Equipobasket.isEmpty()) {
            System.out.println("|  |");
        } else {
            for (int i = Equipobasket.size() - 1; i >= 0; i--) {
                System.out.println("|" + Equipobasket.get(i) + "|");
               
            }
        }
        System.out.println(" --");
    }

    
    private static void CalculasPorcentajeEquipoCompleto(ArrayList<String> Equipobasket) {
        int contador = 0;
        for (int i = 0; i < Equipobasket.size(); i++) {
            if (Equipobasket.get(i) != null) {
                contador++;
            }
        }
        System.out.println("Cantidad actual de jugadores en el equipo: " + contador);
    }

    }

