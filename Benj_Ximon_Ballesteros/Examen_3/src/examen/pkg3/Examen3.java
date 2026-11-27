/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen.pkg3;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class Examen3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<String> baloncesto = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        for (int i = 0; i < 5; i++) {
            baloncesto.add("");
        }
        System.out.print("[");
        for (int i = 0; i < baloncesto.size(); i++) {
            System.out.print(baloncesto.get(i));
            if (i < baloncesto.size() - 1){
                System.out.print(",");
            }  
        }
        System.out.println("]");
        
        int opc;
        do {
            opc = menu();

            switch (opc) {

                case 1:
                    int posicion = -1;
                    while (posicion < 0 || posicion > 4) {                        
                    System.out.println("Dime en que posicion poner:");
                      posicion = scanner.nextInt();
                    }
                    System.out.println("Dime nombre de jugador:");
                    String nombreJugador = scanner.nextLine();
                    scanner.nextLine();
                    System.out.println(add(baloncesto, posicion, nombreJugador));
                    break;
                case 2:
                    int posicion2 = -1;
                    while (posicion2 < 0 || posicion2 > 4) {                        
                    System.out.println("Dime que posicion eliminar:");
                      posicion2 = scanner.nextInt();
                    }
                    System.out.println(remove(baloncesto, posicion2));
                    break;
                case 3:
                    show(baloncesto);
                    break;
                case 4:
                    porcentaje(baloncesto);
                    break;
                case 5:
                    exit(baloncesto);
                    break;
                default:
                    System.out.println("Opcion no valida (1-5) vuelve a intentar!");
            }

        } while (opc != 5);
    
    }

    private static int menu() {
        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.println("-- Menu --");
        System.out.println("1. Anadir jugador");
        System.out.println("2. Eliminar jugador");
        System.out.println("3. Mostrar el equipo en orden inverso");
        System.out.println("4. Calcular porcentaje");
        System.out.println("5. Salir menu");
        System.out.println("dame opcion:");

        int opc = scanner.nextInt();
        return opc;
    }

    private static void exit(ArrayList<String> baloncesto) {
        baloncesto.clear();
        System.out.println("Has vaciado todos los elementos y has finalizado la ejecucion del progrmama!");           
    }

    private static void show(ArrayList<String> baloncesto) {
        System.out.print("[");
        for (String basket : baloncesto) {
            if (!basket.equalsIgnoreCase("")){
                System.out.print(baloncesto + ", ");
            }   
        }
        System.out.println("]");         
    }

    private static boolean add(ArrayList<String> baloncesto, int posicion, String nombreJugador) {
        for (String basket : baloncesto) {
            if(!baloncesto.get(posicion).equalsIgnoreCase("")){
                System.out.println("La posicion " + posicion + " esta ocupada!");
                return false;
            } 
        }
        if(!baloncesto.get(posicion).equalsIgnoreCase(nombreJugador)){
            System.out.println("Jugador ya existe");
            return false;
        }else{
            baloncesto.set(posicion, nombreJugador);
            return true;
        }
            
    }

    private static boolean remove(ArrayList<String> baloncesto, int posicion2) {
            if(baloncesto.get(posicion2).equalsIgnoreCase("")){
                System.out.println(posicion2 + " ya estaba libre!");
                return false;
            } else {
                baloncesto.set(posicion2, "");
                System.out.println("Jugador eliminado. La posicion " + posicion2 + " ya esta libre");
                return true;
            }
        
    }

    private static void porcentaje(ArrayList<String> baloncesto) {
        double counter = 0.0;
         
        for (String basket : baloncesto) {
            if (!basket.equalsIgnoreCase("")){
                System.out.print(baloncesto + ", ");
                counter++;
            }   
        }
        System.out.println("El equipo esta completo al " + (counter/5) * 100 + "%");
    }

    
    
    
    
    
    
}
