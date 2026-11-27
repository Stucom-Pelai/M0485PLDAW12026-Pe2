/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen.pkg3;

import java.util.Scanner;

/**
 *
 * @author aarkr
 */
public class Examen3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner scanner = new Scanner(System.in);
        String array[] = new String[5];
        int opc;
        
        do {            
            System.out.println("");
            for (int i = array.length - 1; i >= 0; i--) {
                System.out.println("|" + "" + "|");
            }
            System.out.println("");
            
            opc = menu();
            switch (opc) {
                case 1: AñadirJugador(array); break;
                case 2: EliminarLugador(array); break;
                case 3: MostarElEquipoOrdenInverso(array); break;
                case 4: CalcularPorcentajeOcuapdasYCalculaElPorcentaje(array); break;
                case 5: MostrarSalir(array); break;
            }
            } while (opc != 0);
        }

  
    private static int menu() {
      Scanner scanner = new Scanner (System.in);
        System.out.println("--------------");
        System.out.println("1. Anyadir jugador: ");
        System.out.println("2. Eliminar jugador: ");
        System.out.println("3. Mostar el equipo en orden inverso: ");
        System.out.println("4. Calcular porcentaje de equipo completo: ");
        System.out.println("5. Salir: ");
        System.out.println("--------------");
        return scanner.nextInt();
    }

   
    private static void MostrarSalir(String[] array) {
        System.out.println("Saliendo...");
    }

    private static void AñadirJugador(String[] array) {
      Scanner scanner = new Scanner(System.in);
        System.out.println("Anyadir: ");
      
        String nombre = scanner.nextLine().trim();
        int libre = 0;
        for (int i = 0; i < array.length; i++) {
            {
            libre = i;
            break;
        }
        }    
     if (libre != -1) {
            
        } else {
            System.out.println("La posicion ya esta ocupada: ");
        }
    }
    

    private static void EliminarLugador(String[] array) {
        
    }

    private static void MostarElEquipoOrdenInverso(String[] array) {
        
    }

    private static void CalcularPorcentajeOcuapdasYCalculaElPorcentaje(String[] array) {
        
    }
}
    
    
    
    

