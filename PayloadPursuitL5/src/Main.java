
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
        Player[] players = new Player[100];
        int playerCount = 0;


        int choice = 0;

        while (choice != 5) {

            System.out.println("==========================");
            System.out.println("     PAYLOAD PURSUIT      ");
            System.out.println("==========================");

            System.out.println();
            System.out.println("Welcome to Payload Pursuit!");
            System.out.println();

            System.out.println();
            System.out.println("========== MAIN MENU ==========");
            System.out.println("1. Play Match");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Search Player History");
            System.out.println("4. Compare Players");
            System.out.println("5. Search Players by Wins");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Please enter a number.");
                scanner.nextLine();
                continue;
            }

            if (choice == 1) {
                int currentTarget = RuleConfig.INITIAL_TARGET;
                System.out.println("Starting a new match...");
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

                int player1Index = findPlayer(players, playerCount, name1);

                Player player1;




                if (player1Index == -1) {
                    player1 = new Player(name1);
                    players[playerCount] = player1;
                    playerCount++;
                } else {
                    player1 = players[player1Index];
                }
                player1.resetMatchStats();

                int player2Index = findPlayer(players, playerCount, name2);

                Player player2;


                if (player2Index == -1) {
                    player2 = new Player(name2);
                    players[playerCount] = player2;
                    playerCount++;
                } else {
                    player2 = players[player2Index];
                }
                player2.resetMatchStats();

// Randomly decide who goes first in Round 1
                int firstPlayer = random.nextInt(2);

// Play five rounds
                for (int round = 1; round <= RuleConfig.ROUNDS_PER_MATCH; round++) {

                    System.out.println();
                    System.out.println("========== ROUND " + round + " ==========");

                    Player currentPlayer;
                    Player secondPlayer;

                    // Alternate the turn order
                    if ((firstPlayer + round - 1) % 2 == 0) {
                        currentPlayer = player1;
                        secondPlayer = player2;
                    } else {
                        currentPlayer = player2;
                        secondPlayer = player1;
                    }

                    System.out.println(currentPlayer.getName() + " goes first!");
                    System.out.println(secondPlayer.getName() + " goes second!");

                    // Create a fresh deck for this round
                    Deck deck = new Deck();
                    deck.shuffle();

                    playTurn(currentPlayer, deck, scanner, currentTarget);
                    playTurn(secondPlayer, deck, scanner, currentTarget);
                    currentPlayer.addToCumulativeScore(currentPlayer.getScore());
                    secondPlayer.addToCumulativeScore(secondPlayer.getScore());

                    // Check whether both players undershot or overshot
                    if (currentPlayer.getTotal() < currentTarget
                            && secondPlayer.getTotal() < currentTarget) {

                        currentTarget = currentTarget
                                + RuleConfig.UNDERSHOOT_TARGET_SHIFT;

                        System.out.println("Both players undershot!");
                        System.out.println("Target increased to: " + currentTarget);

                    } else if (currentPlayer.getTotal() > currentTarget
                            && secondPlayer.getTotal() > currentTarget) {

                        currentTarget = currentTarget
                                - RuleConfig.OVERSHOOT_TARGET_SHIFT;

                        System.out.println("Both players overshot!");
                        System.out.println("Target decreased to: " + currentTarget);

                    } else {

                        System.out.println("Target remains unchanged: " + currentTarget);
                    }

                    System.out.println();
                    System.out.println("===== ROUND RESULTS =====");
                    System.out.println(currentPlayer.getName()
                            + " - Round Score: " + currentPlayer.getScore()
                            + " | Match Total: " + currentPlayer.getCumulativeScore());

                    System.out.println(secondPlayer.getName()
                            + " - Round Score: " + secondPlayer.getScore()
                            + " | Match Total: " + secondPlayer.getCumulativeScore());        }

                // Display final match results
                System.out.println();
                System.out.println("========== FINAL MATCH RESULTS ==========");

                System.out.println(player1.getName() + " - Total Score: "
                        + player1.getCumulativeScore());

                System.out.println(player2.getName() + " - Total Score: "
                        + player2.getCumulativeScore());

// Determine the overall match winner
                if (player1.getCumulativeScore() < player2.getCumulativeScore()) {

                    player1.addWin();
                    System.out.println(player1.getName() + " wins the match!");

                } else if (player2.getCumulativeScore() < player1.getCumulativeScore()) {

                    player2.addWin();
                    System.out.println(player2.getName() + " wins the match!");

                } else {

                    System.out.println("The match is a draw!");
                }
                player1.addMatchPlayed();
                player2.addMatchPlayed();
                System.out.println(player1.getName() + " wins recorded: " + player1.getWins());
                System.out.println(player2.getName() + " wins recorded: " + player2.getWins());

            } else if (choice == 2) {
                displayLeaderboard(players, playerCount);
            } else if (choice == 3) {
                searchPlayerHistory(players, playerCount, scanner);
            }
            else if (choice == 4) {
                comparePlayerRecords(players, playerCount, scanner);
            }else if (choice == 5) {
                searchPlayersByWins(players, playerCount, scanner);
            }else if (choice == 6) {
                System.out.println("Thanks for playing Payload Pursuit!");
            } else {
                System.out.println("Invalid choice. Please select 1-4.");
            }
        }
        scanner.close();
    }

    public static void playTurn(Player player, Deck deck, Scanner scanner, int target) {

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
        int aceCount = 0;

// Draw cards and calculate the initial total
        for (int i = 0; i < guess; i++) {
            Card card = deck.drawCard();
            System.out.println(card + " - Value: " + card.getValue());

            total = total + card.getValue();

            if (card.isAce()) {
                aceCount++;
            }
        }

// Find the best total by testing different Ace values

        int bestTotal = total;
        int smallestDifference = Math.abs(total - target);

// Try changing each Ace from 11 to 1
        for (int i = 1; i <= aceCount; i++) {

            int possibleTotal = total - (i * 10);
            int difference = Math.abs(possibleTotal - target);

            if (difference < smallestDifference) {
                smallestDifference = difference;
                bestTotal = possibleTotal;
            }
        }

// Store the optimised total
        total = bestTotal;
        player.setTotal(total);

// Calculate Variant A score
        int score;

        if (total < target) {
            score = target - total;
        } else if (total > target) {
            score = (total - target)
                    * RuleConfig.OVERSHOOT_MULTIPLIER;
        } else {
            score = RuleConfig.PERFECT_HIT_BONUS;
        }

        player.setScore(score);

        System.out.println();
        System.out.println("Card Total: " + player.getTotal());
        System.out.println("Round Score: " + player.getScore());
    }
    public static int findPlayer(Player[] players, int playerCount, String name) {

        for (int i = 0; i < playerCount; i++) {

            if (players[i].getName().equalsIgnoreCase(name)) {
                return i;
            }
        }

        return -1;
    }

    public static void displayLeaderboard(Player[] players, int playerCount) {

        System.out.println();
        System.out.println("========== LEADERBOARD ==========");

        if (playerCount == 0) {
            System.out.println("No player records found.");
            return;
        }

        // Create a copy so the original player records stay in order
        Player[] leaderboard = new Player[playerCount];

        for (int i = 0; i < playerCount; i++) {
            leaderboard[i] = players[i];
        }

// Sort by wins, highest first
        for (int i = 0; i < playerCount - 1; i++) {

            for (int j = 0; j < playerCount - 1 - i; j++) {

                if (leaderboard[j].getWins() < leaderboard[j + 1].getWins()) {

                    Player temp = leaderboard[j];
                    leaderboard[j] = leaderboard[j + 1];
                    leaderboard[j + 1] = temp;
                }
            }
        }

// Display sorted leaderboard
        for (int i = 0; i < playerCount; i++) {
            System.out.println(leaderboard[i].getName()
                    + " - Wins: " + leaderboard[i].getWins());
        }
    }

    public static void searchPlayerHistory(Player[] players, int playerCount, Scanner scanner) {

        System.out.println();
        System.out.println("========== PLAYER HISTORY ==========");

        System.out.print("Enter the player's name to search: ");
        String name = scanner.nextLine().trim();

        int playerIndex = findPlayer(players, playerCount, name);

        if (playerIndex == -1) {
            System.out.println("Player not found.");
        } else {
            Player player = players[playerIndex];

            System.out.println("Player: " + player.getName());
            System.out.println("Total Match Wins: " + player.getWins());
            System.out.println("Matches Played: " + player.getMatchesPlayed());
        }
    }

    public static void comparePlayers(Player player1, Player player2) {

        System.out.println();
        System.out.println("========== PLAYER COMPARISON ==========");

        System.out.println(player1.getName() + " - Wins: " + player1.getWins());
        System.out.println(player2.getName() + " - Wins: " + player2.getWins());

        if (player1.getWins() > player2.getWins()) {

            System.out.println(player1.getName() + " has more wins!");

        } else if (player2.getWins() > player1.getWins()) {

            System.out.println(player2.getName() + " has more wins!");

        } else {

            System.out.println("Both players have the same number of wins!");
        }
    }

    public static void comparePlayerRecords(Player[] players, int playerCount, Scanner scanner) {

        System.out.print("Enter the first player's name: ");
        String name1 = scanner.nextLine().trim();

        System.out.print("Enter the second player's name: ");
        String name2 = scanner.nextLine().trim();

        int index1 = findPlayer(players, playerCount, name1);
        int index2 = findPlayer(players, playerCount, name2);

        if (index1 == -1 || index2 == -1) {
            System.out.println("One or both players could not be found.");
            return;
        }

        comparePlayers(players[index1], players[index2]);
    }

    public static void searchPlayersByWins(Player[] players, int playerCount, Scanner scanner) {

        System.out.print("Enter the minimum number of wins to search for: ");

        int minimumWins = scanner.nextInt();
        scanner.nextLine();

        System.out.println();
        System.out.println("Players with more than " + minimumWins + " wins:");

        boolean found = false;

        for (int i = 0; i < playerCount; i++) {

            if (players[i].getWins() > minimumWins) {

                System.out.println(players[i].getName()
                        + " - Wins: " + players[i].getWins());

                found = true;
            }
        }

        if (!found) {
            System.out.println("No players found with more than "
                    + minimumWins + " wins.");
        }
    }



}
