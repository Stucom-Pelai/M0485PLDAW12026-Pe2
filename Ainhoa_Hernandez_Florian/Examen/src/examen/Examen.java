  package examen;
    
 /**
 *
 * @author Usuario
 */


import java.util.ArrayList;
import java.util.Scanner;

public class Examen {

    private static final int MAX_CAPACIDAD = 5;

    public static void main(String[] args) {
     
        ArrayList<String> baloncesto = new ArrayList<>();
        for (int i = 0; i < MAX_CAPACIDAD; i++) {
            baloncesto.add(null);
        }

        Scanner scanner = new Scanner(System.in);
        int opc;

        do {
            System.out.println("");
            opc = menu(scanner);

            switch (opc) {
                case 1:
                    anadirJugador(baloncesto, scanner);
                    break;
                case 2:
                    eliminarJugador(baloncesto, scanner);
                    break;
                case 3:
                    mostrarEquipoOrdenInverso(baloncesto);
                    break;
                case 4:
                    calcularPorcentajeEquipo(baloncesto);
                    break;
                case 5:
                    System.out.println("Saliendo del menu...");
                    break;
                default:
                    System.out.println("Intentalo de nuevo");
            }
        } while (opc != 5);

        scanner.close();
    }

    public static int menu(Scanner scanner) {
        System.out.println("1) Añadir Jugador");
        System.out.println("2) Eliminar Jugador");
        System.out.println("3) Mostrar equipo en orden inverso");
        System.out.println("4) Calcular porcentaje de equipo completo");
        System.out.println("5) Salir del menu");
        System.out.print("Elige una opcion: ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1; // cae en el default del switch
        }
    }

    public static void anadirJugador(ArrayList<String> baloncesto, Scanner scanner) {
        int posicion = 0;
        boolean posicionValida = false;
        do {
            System.out.print("Elige posicion (1-" + MAX_CAPACIDAD + "): ");
            String texto = scanner.nextLine().trim();
            try {
                posicion = Integer.parseInt(texto);
                if (posicion >= 1 && posicion <= MAX_CAPACIDAD) {
                    posicionValida = true;
                } else {
                    System.out.println("La posicion debe estar entre 1 y " + MAX_CAPACIDAD);
                }
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero valido");
            }
        } while (!posicionValida);

        String nombre;
        do {
            System.out.print("Que jugador quieres añadir?: ");
            nombre = scanner.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacio. Intentalo de nuevo.");
            }
        } while (nombre.isEmpty());

        if (existeJugador(baloncesto, nombre)) {
            System.out.println("El jugador ya existe");
            return;
        }

        String anterior = baloncesto.get(posicion - 1);
        baloncesto.set(posicion - 1, nombre);

        if (anterior != null) {
            System.out.println("Jugador " + nombre + " ocupa la posicion " + posicion
                    + " (sustituye a " + anterior + ")");
        } else {
            System.out.println("Jugador " + nombre + " añadido en la posicion " + posicion);
        }
    }

    public static void eliminarJugador(ArrayList<String> baloncesto, Scanner scanner) {
        System.out.print("Introduce el nombre del jugador a eliminar: ");
        String nombre = scanner.nextLine().trim();

        for (int i = 0; i < baloncesto.size(); i++) {
            String jugador = baloncesto.get(i);
            if (jugador != null && jugador.equalsIgnoreCase(nombre)) {
                baloncesto.set(i, null); // deja el hueco libre
                System.out.println("Jugador eliminado");
                return;
            }
        }
        System.out.println("No se ha encontrado el jugador");
    }

    public static void mostrarEquipoOrdenInverso(ArrayList<String> baloncesto) {
        if (contarJugadores(baloncesto) == 0) {
            System.out.println("El equipo esta vacio");
            return;
        }

        for (int i = baloncesto.size() - 1; i >= 0; i--) {
            String jugador = baloncesto.get(i);
            System.out.println((i + 1) + ": " + (jugador != null ? jugador : "(vacia)"));
        }
    }

    public static void calcularPorcentajeEquipo(ArrayList<String> baloncesto) {
        double porcentaje = (contarJugadores(baloncesto) * 100.0) / MAX_CAPACIDAD;
        System.out.println("El equipo esta completo al " + String.format("%.2f", porcentaje) + "%");
    }

    private static int contarJugadores(ArrayList<String> baloncesto) {
        int contador = 0;
        for (String jugador : baloncesto) {
            if (jugador != null) {
                contador++;
            }
        }
        return contador;
    }

    private static boolean existeJugador(ArrayList<String> baloncesto, String nombre) {
        for (String jugador : baloncesto) {
            if (jugador != null && jugador.equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }
}