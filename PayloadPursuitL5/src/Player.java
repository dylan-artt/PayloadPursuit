
public class Player {

    private String name;
    private int guess;
    private int total;
    private int score;
    private int cumulativeScore;
    private int wins;
    private int matchesPlayed;

    // Constructor
    public Player(String name) {
        this.name = name;
        this.guess = 0;
        this.total = 0;
        this.score = 0;
        this.cumulativeScore = 0;
        this.wins = 0;
        this.matchesPlayed = 0;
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

    public int getCumulativeScore() {
        return cumulativeScore;
    }

    public void addToCumulativeScore(int score) {
        cumulativeScore = cumulativeScore + score;
    }

    public int getWins() {
        return wins;
    }

    public void addWin() {
        wins++;
    }

    public int getMatchesPlayed() {
        return matchesPlayed;
    }

    public void addMatchPlayed() {
        matchesPlayed++;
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

    public void resetMatchStats() {
        guess = 0;
        total = 0;
        score = 0;
        cumulativeScore = 0;
    }
}
