
import java.util.Random;
import java.util.Scanner;

/*
 * COM498 - Algorithms and Data Structures
 * Coursework 2 - Payload Pursuit
 * Variant A
 * Level 2 - Two Player Round
 */

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("==========================");
        System.out.println("     PAYLOAD PURSUIT      ");
        System.out.println("==========================");

        System.out.println();
        System.out.println("Welcome to Payload Pursuit!");
        System.out.println();

        System.out.print("Enter Player 1's name: ");
        String name1 = scanner.nextLine().trim();

        while (name1.isEmpty()) {
            System.out.print("Name cannot be empty. Enter Player 1's name: ");
            name1 = scanner.nextLine().trim();
        }

        System.out.print("Enter Player 2's name: ");
        String name2 = scanner.nextLine().trim();

        while (name2.isEmpty() || name2.equalsIgnoreCase(name1)) {
            System.out.println("Please enter a different, non-empty name.");
            System.out.print("Enter Player 2's name: ");
            name2 = scanner.nextLine().trim();
        }

        Player player1 = new Player(name1);
        Player player2 = new Player(name2);

        int firstPlayer = random.nextInt(2);
        Player currentPlayer;
        Player secondPlayer;

        if (firstPlayer == 0) {
            currentPlayer = player1;
            secondPlayer = player2;
        } else {
            currentPlayer = player2;
            secondPlayer = player1;
        }

        System.out.println();
        System.out.println("--- Turn Order ---");

        System.out.println(currentPlayer.getName() + " will go first!");
        System.out.println(secondPlayer.getName() + " will go second!");

        Deck deck = new Deck();
        deck.shuffle();

        playTurn(currentPlayer, deck, scanner);
        playTurn(secondPlayer, deck, scanner);

        System.out.println();
        System.out.println("===== ROUND RESULTS =====");

        System.out.println(currentPlayer.getName() + ": "
                + currentPlayer.getScore() + " points");

        System.out.println(secondPlayer.getName() + ": "
                + secondPlayer.getScore() + " points");

        if (currentPlayer.getScore() < secondPlayer.getScore()) {

            System.out.println(currentPlayer.getName() + " wins the round!");

        } else if (secondPlayer.getScore() < currentPlayer.getScore()) {

            System.out.println(secondPlayer.getName() + " wins the round!");

        } else {

            System.out.println("It's a draw! Both players have the same score.");

        }
        scanner.close();
    }


    public static void playTurn(Player player, Deck deck, Scanner scanner) {

        System.out.println();
        System.out.println("--- " + player.getName() + "'s Turn ---");
        int guess = 0;
        int maxCards = deck.getRemainingCards();

        if (maxCards == 52) {
            maxCards = 51;
        }

        do {

            System.out.print("How many cards would you like to draw (1-"
                    + maxCards + ")? ");

            if (scanner.hasNextInt()) {
                guess = scanner.nextInt();
            } else {
                System.out.println("Please enter a whole number.");
                scanner.next();
                continue;
            }

            if (guess < 1 || guess > maxCards) {
                System.out.println("Please enter a number between 1 and " + maxCards);
            }

        }
        while (guess < 1 || guess > maxCards);

        player.setGuess(guess);
        int total = 0;
        for (int i = 0; i < guess; i++) {

            Card card = deck.drawCard();

            System.out.println(card + " - Value: " + card.getValue());

            total = total + card.getValue();
        }
        player.setTotal(total);


        int target = RuleConfig.INITIAL_TARGET;
        int score;

        if (total < target) {
            score = target - total;
        }
        else if (total > target)
        {
            score = (total - target) * RuleConfig.OVERSHOOT_MULTIPLIER;

        }
        else {
            score = RuleConfig.PERFECT_HIT_BONUS;
        }

        player.setScore(score);

        System.out.println();
        System.out.println("Card Total: " + player.getTotal());
        System.out.println("Round Score: " + player.getScore());
    }

}
