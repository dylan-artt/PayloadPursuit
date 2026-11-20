
public class Player {

    private String name;
    private int guess;
    private int total;
    private int score;

    // Constructor
    public Player(String name) {
        this.name = name;
        this.guess = 0;
        this.total = 0;
        this.score = 0;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getGuess() {
        return guess;
    }

    public int getTotal() {
        return total;
    }

    public int getScore() {
        return score;
    }

    // Setters
    public void setGuess(int guess) {
        this.guess = guess;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
