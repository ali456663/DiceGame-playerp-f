package se.jensen.ali.DiceGame;

import java.util.Random;
import java.util.Scanner;

public class DiceGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("=== VÄLKOMMEN TILL TRÄNINGSSPELET ===");

        // Skapa spelare 1
        System.out.println("\n--- Spelare 1 ---");
        System.out.print("Ange förnamn: ");
        String firstName1 = scanner.nextLine();
        System.out.print("Ange efternamn: ");
        String lastName1 = scanner.nextLine();
        Player player1 = new Player(firstName1, lastName1);

        // Skapa spelare 2
        System.out.println("\n--- Spelare 2 ---");
        System.out.print("Ange förnamn: ");
        String firstName2 = scanner.nextLine();
        System.out.print("Ange efternamn: ");
        String lastName2 = scanner.nextLine();
        Player player2 = new Player(firstName2, lastName2);

        boolean playing = true;

        while (playing) {
            System.out.println("\n--- MENY ---");
            System.out.println("play - Båda spelarna slår träning två gånger");
            System.out.println("quit - Avsluta spelet");
            System.out.print("Vad vill du göra? ");
            String choice = scanner.nextLine().toLowerCase();

            switch (choice) {
                case "play":
                    // Spela en match
                    playGame(player1, player2, random);
                    break;

                case "quit":
                    System.out.println("Tack för spelet! Hej då! Välkommen Åter");
                    playing = false;
                    break;

                default:
                    System.out.println("Ogiltigt val. Försök igen.");
            }
        }

        scanner.close();
    }

    // Metod för att spela en match
    public static void playGame(Player player1, Player player2, Random random) {
        System.out.println("\n--- MATCH STARTAR ---");

        // Nollställ poängen för en ny match
        player1.resetScore();
        player2.resetScore();

        // Spelare 1 kastar tärning två gånger
        System.out.println(player1.getFullName() + " kastar träning...");
        int roll1_1 = random.nextInt(1, 7);
        int roll1_2 = random.nextInt(1, 7);

        // Lägg till poängen till spelare 1
        player1.addToScore(roll1_1);
        player1.addToScore(roll1_2);

        System.out.println("Första kastet: " + roll1_1);
        System.out.println("Andra kastet: " + roll1_2);
        System.out.println("Total poäng: " + player1.getScore());

        // Spelare 2 kastar tärning två gånger
        System.out.println("\n" + player2.getFullName() + " kastar träning...");
        int roll2_1 = random.nextInt(1, 7);
        int roll2_2 = random.nextInt(1, 7);

        // Lägg till poängen till spelare 2
        player2.addToScore(roll2_1);
        player2.addToScore(roll2_2);

        System.out.println("Första kastet: " + roll2_1);
        System.out.println("Andra kastet: " + roll2_2);
        System.out.println("Total poäng: " + player2.getScore());

        // Jämför resultat och visa vinnare
        System.out.println("\n--- MATCHRESULTAT ---");
        System.out.println(player1.getFullName() + ": " + player1.getScore() + " poäng");
        System.out.println(player2.getFullName() + ": " + player2.getScore() + " poäng");

        if (player1.getScore() > player2.getScore()) {
            System.out.println("Grattis " + player1.getFullName() + " vinner matchen! Brajobat ");
        } else if (player2.getScore() > player1.getScore()) {
            System.out.println("Grattis " + player2.getFullName() + " vinner matchen! Brajobat ");
        } else {
            System.out.println("🤝 Oavgjort! 🤝");
        }
    }
}
