/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen.nuriamoya.ra2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author 7nmoy
 */
public class ExamenNuriaMoyaRA2 {

    static ArrayList<String> names = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        for (int i = 0; i < 5; i++) {
            names.add("");
        }

        boolean isRunning = true;

        while (isRunning) {
            int option = menu();
            switch (option) {

                case 1:
                    // Recibe posición
                    System.out.print("Input position (1-5): ");

                    // User input
                    int userPosition = scanner.nextInt();
                    scanner.nextLine();

                    // Recibe nombre jugador
                    System.out.print("Input player name: ");
                    String playerName = scanner.nextLine();

                    boolean addedPlayer = addPlayer(userPosition, playerName);
                    if (!addedPlayer) {
                        System.out.println("Position " + userPosition + " already occupied!");
                    }
                    break;

                case 2:
                    System.out.print("Give position you wish to remove?: ");
                    int deletePosition = scanner.nextInt();
                    scanner.nextLine();

                    boolean deletePlayer = deletePlayer(deletePosition);
                    if (!deletePlayer) {
                        System.out.println(deletePosition + " was already empty/free.");
                    }
                    break;

                case 3:
                    showPlayers();
                    break;

                case 4:
                    double percent = calculatePercent();
                    System.out.println("Team is complete at " + percent + "%");
                    break;

                case 5:
                    exitClear();
                    System.out.println("Now exiting and deleting all names!");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid option!");
                    break;

            }
        }

    }

    public static int menu() {

        System.out.println("--- Basket team ---");
        System.out.println("1. Add player");
        System.out.println("2. Delete player");
        System.out.println("3. Show team");
        System.out.println("4. Calculate team percent");
        System.out.println("5. Exit");
        System.out.println("-------------------");
        System.out.print("Choose option: ");
        int option = scanner.nextInt();
        scanner.nextLine();

        return option;

    }

    public static void exitClear() {
        names.clear();
    }

    public static boolean addPlayer(int userPosition, String playerName) {

//        boolean addedPlayer;
        if ((userPosition > 5) || (userPosition <= 0)) {
            do {
                System.out.print("Invalid Position! Re-enter: ");
                userPosition = scanner.nextInt();
                scanner.nextLine();
            } while ((userPosition > 5) || (userPosition <= 0));
        }

        int position = userPosition - 1;

        if ((playerName.isEmpty()) || (playerName.equals(" "))) {
            do {
                System.out.print("Invalid Name! Re-enter: ");
                playerName = scanner.nextLine();
            } while ((playerName.isEmpty()) || (playerName.equals(" ")));
        }

        if (names.get(position).equals("")) {
            names.set(position, playerName);
            System.out.println(playerName + " was saved in position " + userPosition);
            return true;
        } else {
            return false;
        }

    }

    public static boolean deletePlayer(int deletePosition) {

        if ((deletePosition > 5) || (deletePosition <= 0)) {
            do {
                System.out.print("Invalid Position! Re-enter: ");
                deletePosition = scanner.nextInt();
                scanner.nextLine();
            } while ((deletePosition > 5) || (deletePosition <= 0));
        }

        int position = deletePosition - 1;

        if (!names.get(position).equals("")) {
            names.set(position, "");
            System.out.println("Player in position " + deletePosition + " has been deleted.");
            return true;
        } else {
            return false;
        }

    }

    public static void showPlayers() {

        boolean foundPlayer = false;

        System.out.print("Team: ");

        // Empieza por última posición, acaba en la primera
        for (int i = 4; i >= 0; i--) {
            if (!names.get(i).equals("")) {
                if (foundPlayer) {
                    System.out.print(", ");
                }
                System.out.print(names.get(i));
                foundPlayer = true;
            }

        }
        if (!foundPlayer) {
            System.out.println("No names where added!");
        }
        System.out.println(" ");
    }

    public static double calculatePercent() {

        double counter = 0.0;

        for (String name : names) {
            if (!name.equals("")) {
                counter++;
            }
        }

        double percent = (counter / names.size()) * 100;

        return percent;
    }

}
