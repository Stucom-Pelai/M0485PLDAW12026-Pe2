/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen_ra2_equipodebasket;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author sabag
 */
public class Examen_RA2_EquipodeBasket {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<String> basketTeam = new ArrayList<>();

        int opc;
        fillPositionsAuto(basketTeam);
        Scanner scanner = new Scanner(System.in);

        do {
            opc = menu();
            switch (opc) {
                case 1:
                    int position;
                    String player;

                    System.out.print("PLayer's Position? (1 - 5): ");
                    position = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Player's Name? ");
                    player = scanner.nextLine();

                    addPlayer(basketTeam, position, player);
                    break;
                case 2:
                    int playerPosition;
                    System.out.print("Player's Position? ");
                    playerPosition = scanner.nextInt();

                    deletePlayer(basketTeam, playerPosition);
                    break;
                case 3:
                    showTeam(basketTeam);
                    break;
                case 4:
                    calculateCompleteTeam(basketTeam);
                    break;
            }
        } while (opc != 5);

    }

    private static void fillPositionsAuto(ArrayList<String> basketTeam) {
        boolean posicionLibre = false;

        for (int i = 0; i < basketTeam.size(); i++) {
            if (posicionLibre == false) {
                System.out.println("");
            }
        }
    }

    private static int menu() {
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("--------------------------------------------------");
            System.out.println("1. Add Player");
            System.out.println("2. Delete Player");
            System.out.println("3. Show Team in Reversed Order");
            System.out.println("4. Calculate Percentage of the Complete Team");
            System.out.println("5. Exit Menu");
            System.out.println("--------------------------------------------------");
            System.out.print("Choose an Option: ");
            option = scanner.nextInt();

            if (option < 1 || option > 5) {
                System.out.println("Invalid option. Try again.");
            }

        } while (option < 1 || option > 5);
        return option;
    }

    private static void showTeam(ArrayList<String> basketTeam) {
        for (int i = 0; i < basketTeam.size(); i++) {
            System.out.print(basketTeam.get(i));
        }
    }

    private static boolean addPlayer(ArrayList<String> basketTeam, int position, String player) {
        //si la posicion esta libre:
        for (int i = 0; i < basketTeam.size(); i++) {
            if (basketTeam.get(i).equals("")) {
                basketTeam.add(player);
                System.out.println("Jugador " + player + " añadido en la posicion " + position);
                return true;
            }
        }
        //si la posiciion esta ocupada:
        for (int i = 0; i < basketTeam.size(); i++) {
            if (basketTeam.get(i).equals(player)) {
                System.out.println("La posicion " + position + " ya estaba ocupada.");
                return false;
            }

        }
        return true;
    }

    private static boolean deletePlayer(ArrayList<String> basketTeam, int playerPosition) {
        
    }

    private static void calculateCompleteTeam(ArrayList<String> basketTeam) {
        
    }
}
