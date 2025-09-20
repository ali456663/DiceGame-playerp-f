package se.jensen.ali.DiceGame;

public class Player {
    private String firstname;
    private String lastname;
    private int score;

    // Konstruktor
    public Player(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.score = 0; // Score sätts initialt till 0
    }

    // Metod för att lägga till poäng
    public void addToScore(int points) {
        this.score += points;
    }

    // Metod för att få fullständigt namn
    public String getFullName() {
        return firstname + " " + lastname;
    }

    // Getter för score
    public int getScore() {
        return score;
    }

    // Metod för att nollställa score (för flera matcher)
    public void resetScore() {
        this.score = 0;
    }
}

