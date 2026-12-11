
public class MatchRecord {

    private String playerName;
    private String opponentName;
    private int playerScore;
    private int opponentScore;
    private String result;

    public MatchRecord(String playerName, String opponentName,
                       int playerScore, int opponentScore, String result) {

        this.playerName = playerName;
        this.opponentName = opponentName;
        this.playerScore = playerScore;
        this.opponentScore = opponentScore;
        this.result = result;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getOpponentName() {
        return opponentName;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    public int getOpponentScore() {
        return opponentScore;
    }

    public String getResult() {
        return result;
    }
}
