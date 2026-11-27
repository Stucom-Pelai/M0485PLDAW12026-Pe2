/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen.ra2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author xiang
 */
public class ExamenRA2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        ArrayList<String> pos = new ArrayList<String>();
        for (int i = 0; i < 5; i++) {
            pos.add("");
        }
        int opc;
        do {
            opc = menu();
            int posicion = 0;
            String nombre = null;
            switch (opc) {
                case 1:
                    System.out.println("Introduce la posición:");
                    posicion = sc.nextInt();
                    sc.nextLine();
                    while (posicion < 1 || posicion > 5) {
                        System.out.println("Error, vuelve a introducir la posición:");
                        posicion = sc.nextInt();
                        sc.nextLine();
                    }
                    System.out.println("Introduce el nombre:");
                    nombre = sc.nextLine();
                    while (nombre.equals("")|| nombre.equals(" ")) {
                        System.out.println("Error, vuelve a introducir el nombre:");
                        nombre = sc.nextLine();
                    }
                    boolean añade = addPlayer(pos, posicion, nombre);
                    System.out.println("Se añadió el jugador? " + añade);
                    break;
                case 2:
                    System.out.println("Introduce la posición:");
                    posicion = sc.nextInt();
                    while (posicion < 1 || posicion > 5) {
                        System.out.println("Introduce la posición:");
                        posicion = sc.nextInt();
                    }
                    boolean elimina = removePlayer(pos, posicion);
                    System.out.println("Se eliminó el jugador? " + elimina);
                    break;
                case 3:
                    showInverse(pos);
                    break;
                case 4:
                    double per = percentEquip(pos);
                    System.out.println("El equipo está completo al " + per + "%");
                    break;
                case 5:
                    exit(pos);
                    opc = -1;
                    break;
                default:
                    System.out.println("Opción incorrecta, selecciona al rango de 1 - 5");
                    break;
            }
        } while (opc != -1);
    }

    private static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("---------------------------------------------");
        System.out.println("Selecciona tu opciòn:");
        System.out.println("1. Añadir jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar equipo en orden inverso");
        System.out.println("4. Calcular porcentaje de equipo completo");
        System.out.println("5. Salir");
        System.out.println("---------------------------------------------");
        System.out.println("Introduce tu opción");
        return sc.nextInt();
    }

    private static boolean addPlayer(ArrayList<String> pos, int posicion, String nombre) {
        boolean found = false;
        if (!pos.get(posicion - 1).equals("")) {
            found = true;
        }
        if (found) {
            System.out.println("La posición " + posicion + " ya está ocupada.");
            return false;
        } else {
            pos.set(posicion - 1, nombre);
            System.out.println("Jugador " + nombre + " añadida en la posición " + posicion);
            return true;
        }
    }

    private static boolean removePlayer(ArrayList<String> pos, int posicion) {
        boolean found = false;
        if (!pos.get(posicion - 1).equals("")) {
            found = true;
        }
        if (found) {
            pos.set(posicion - 1, "");
            System.out.println("Jugador eliminado. La posición " + posicion + " ya está libre.");
            return true;
        } else {
            System.out.println("La posicion " + posicion + " ya estaba libre.");
            return false;
        }
    }

    private static void showInverse(ArrayList<String> pos) {
        for (int i = pos.size() - 1; i >= 0; i--) {
            if (!pos.get(i).equals("")) {
                if (i == pos.size() - (pos.size())) {
                    System.out.print(pos.get(i));
                } else {
                    System.out.print(pos.get(i) + ", ");
                }
            }
        }
        System.out.println("");
    }

    private static double percentEquip(ArrayList<String> pos) {
        double count = 0;
        for (int i = 0; i < pos.size(); i++) {
            if (!pos.get(i).equals("")) {
                count++;
            }
        }
        double num = (count * 100);
        double percent = (num / (double) pos.size());
        return percent;
    }

    private static void exit(ArrayList<String> pos) {
        for (int i = 0; i < 5; i++) {
            pos.removeLast();
        }
        for (int i = pos.size(); i > 0; i--) {
            if (!pos.getLast().equals("")) {
                if (i == pos.size() - (pos.size() - 1)) {
                    System.out.print(pos.getLast());
                } else {
                    System.out.print(pos.getLast() + ", ");
                }
            }
        }
        System.out.println("");
    }
}
