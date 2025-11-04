package com.murshitha;
import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Welcome to the Battle Game ===");
        System.out.print("Enter Player 1 name: ");
        String name1 = sc.nextLine();
        Player1 player1 = new Player1(name1, "Sword", 100);

        System.out.print("Enter Player 2 name: ");
        String name2 = sc.nextLine();
        System.out.print("Does Player 2 have armour? (yes/no): ");
        boolean armour = sc.nextLine().equalsIgnoreCase("yes");
        Player2 player2 = new Player2(name2, "Gun", 100, armour);

        System.out.println("\n--- Let the battle begin! ---\n");

        while (true) {
            System.out.println("Player 1 (" + player1.getName() + ") health: " + player1.getHealth());
            System.out.println("Player 2 (" + player2.getName() + ") health: " + player2.getHealth());

            System.out.println("\nChoose an action:");
            System.out.println("1. Player 1 shoots Player 2 with Gun 1");
            System.out.println("2. Player 1 shoots Player 2 with Gun 2");
            System.out.println("3. Player 2 shoots Player 1 with Gun 1");
            System.out.println("4. Player 2 shoots Player 1 with Gun 2");
            System.out.println("5. Heal Player 1");
            System.out.println("6. Heal Player 2");
            System.out.println("7. Exit game");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> player2.damageByGun1();
                case 2 -> player2.damageByGun2();
                case 3 -> player1.damageByGun1();
                case 4 -> player1.damageByGun2();
                case 5 -> player1.heal();
                case 6 -> player2.heal();
                case 7 -> {
                    System.out.println("Exiting game... Bye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }

            if (player1.getHealth() <= 0 || player2.getHealth() <= 0) {
                System.out.println("\n=== GAME OVER ===");
                if (player1.getHealth() <= 0 && player2.getHealth() <= 0)
                    System.out.println("It’s a Draw!");
                else if (player1.getHealth() <= 0)
                    System.out.println(player2.getName() + " wins!");
                else
                    System.out.println(player1.getName() + " wins!");
                break;
            }
            System.out.println("----------------------------------");
        }
    }
}

