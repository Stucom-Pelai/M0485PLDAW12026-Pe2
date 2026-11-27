/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenra2;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author lzhao
 */
public class ExamenRA2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> equipo = new ArrayList<String>();
        for (int i = 1; i < 5; i++) {
            equipo.add("''''");
        }
        equipo.set(1, "Maria");
        equipo.set(2, "Maria");
        int opc;
        do{
            opc = menu();
            switch (opc) {
                case 1:
                    System.out.println("Dame un nombre del jugador");
                    String jugador = sc.nextLine();
                    System.out.println("Dame la posicion(1-5)");
                    int posicion = sc.nextInt();
                    boolean nombre1 = add(equipo, jugador, posicion);
                    System.out.println(nombre1);
                    break;
                case 2:
                    System.out.println("Dame la posicion(1-5)");
                    int posicion2 = sc.nextInt();
                    boolean nom = remove(equipo, posicion2);
                    System.out.println(nom);
                case 3:
                    mostrar(equipo);
                case 4:
                    calcular(equipo);
                case 5:
                    exit(equipo);
                    opc = 0;
            }
        }while(opc != 0);
    }
    private static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - Añadir jugador");
        System.out.println("2 - Eliminar jugador");
        System.out.println("3 - Mostrar el equipo en orden inverso");
        System.out.println("4 - Calcular porcentaje de equipo completo");
        System.out.println("5 - Exit");
        System.out.println("");
        System.out.println("Selecciona tu opción");
        return sc.nextInt();
    }

    private static boolean add(ArrayList<String> equipo, String jugador, int posicion) {
        for (int i = 0; i < equipo.size(); i++) {
            if(!equipo.get(posicion).equals("''''")){
                System.out.println("La pisición " + posicion + "ya está ocupada");
                return false;
            }else{
                equipo.set(posicion, jugador);
                System.out.println("Jugador " + jugador + "añadido en la posicion " + posicion);
                return true;
            }
            
        }
        return false; 
    }

    private static boolean remove(ArrayList<String> equipo, int posicion2) {
        for (int i = 0; i < equipo.size(); i++) {
            if(!equipo.get(posicion2).equals("''''")){
                equipo.set(posicion2, "''''");
                System.out.println("Jugador eliminado. La posición " + posicion2 + "ahora está libre");
                return true;
            }else{
                System.out.println("La posiciob" + posicion2 + "ya estaba libra");
                return false;
            }
        }
        return false;
    }

    private static void mostrar(ArrayList<String> equipo) {
        System.out.print("Equipo: ");
        for (int i = 0; i < equipo.size(); i++) {
            if(!equipo.get(i).equals("''''")){
                System.out.print(equipo.get(i) + ",");
            }
        }
    }

    private static void calcular(ArrayList<String> equipo) {
        int po = 2;
        int num = 5;
        for (int i = 0; i < equipo.size(); i++) {
            if(!equipo.get(i).equals("''''")){
                po++;
                double nume = (po / num * 100);
            }
        }
    }

    private static void exit(ArrayList<String> equipo) {
        for (int i = 0; i < equipo.size()-1; i++) {
            equipo.removeLast();
            
        }
    }

}
