
import java.util.Random;
import java.util.Scanner;

//PAYLOAD PURSUIT VARIANT A

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        PlayerList players = new PlayerList();
        MatchRecordList matchRecords = new MatchRecordList();


        int choice = 0;

        while (choice != 10) {

            System.out.println("==========================");
            System.out.println("     PAYLOAD PURSUIT      ");
            System.out.println("==========================");

            System.out.println();
            System.out.println("Welcome to Payload Pursuit!");
            System.out.println();

            System.out.println("========== MAIN MENU ==========");
            System.out.println("1. Play Match");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Search Player History");
            System.out.println("4. Compare Players");
            System.out.println("5. Search Players by Wins");
            System.out.println("6. Simulate Bot Match");
            System.out.println("7. View Player Statistics");
            System.out.println("8. View Player Achievements");
            System.out.println("9. View Player Match History");
            System.out.println("10. Exit");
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

                int currentTarget = RuleConfig.Target;

                System.out.println("Starting a new match...");
                System.out.print("Enter Player 1's name: ");
                String name1 = scanner.nextLine().trim();

                while (name1.isEmpty()) {
                    System.out.print("Name cannot be empty. Enter Player 1's name: ");
                    name1 = scanner.nextLine().trim();
                }

                System.out.print("Would you like to play against a bot? (y/n): ");
                String botChoice = scanner.nextLine().trim();

                while (!botChoice.equalsIgnoreCase("y")
                        && !botChoice.equalsIgnoreCase("n")) {

                    System.out.print("Please enter y or n: ");
                    botChoice = scanner.nextLine().trim();
                }

                boolean player2IsBot = botChoice.equalsIgnoreCase("y");

                String name2;

                if (player2IsBot) {

                    name2 = generateBotName(random);

                    while (name2.equalsIgnoreCase(name1)) {
                        name2 = generateBotName(random);
                    }

                    System.out.println("Your opponent is " + name2);

                } else {

                    System.out.print("Enter Player 2's name: ");
                    name2 = scanner.nextLine().trim();

                    while (name2.isEmpty() || name2.equalsIgnoreCase(name1)) {
                        System.out.println("Please enter a different, non-empty name.");
                        System.out.print("Enter Player 2's name: ");
                        name2 = scanner.nextLine().trim();
                    }
                }

                Player player1 = players.findPlayer(name1);

                if (player1 == null) {
                    player1 = new Player(name1);
                    players.add(player1);
                }

                player1.resetMatchStats();

                Player player2;

                if (player2IsBot) {

                    player2 = new Player(name2);

                }
                else {

                    player2 = players.findPlayer(name2);

                    if (player2 == null) {
                        player2 = new Player(name2);
                        players.add(player2);
                    }
                }

                player2.resetMatchStats();


                int firstPlayer = random.nextInt(2);


                for (int round = 1; round <= RuleConfig.MatchRounds; round++) {

                    System.out.println();
                    System.out.println("========== ROUND " + round + " ==========");

                    Player currentPlayer;
                    Player secondPlayer;


                    if ((firstPlayer + round - 1) % 2 == 0) {
                        currentPlayer = player1;
                        secondPlayer = player2;
                    } else {
                        currentPlayer = player2;
                        secondPlayer = player1;
                    }

                    System.out.println(currentPlayer.getName() + " goes first!");
                    System.out.println(secondPlayer.getName() + " goes second!");

                    Deck deck = new Deck();
                    deck.shuffle();

                    if (currentPlayer == player2 && player2IsBot) {
                        playBotTurn(currentPlayer, deck, random, currentTarget);
                    } else {
                        playTurn(currentPlayer, deck, scanner, currentTarget);
                    }

                    if (secondPlayer == player2 && player2IsBot) {
                        playBotTurn(secondPlayer, deck, random, currentTarget);
                    } else {
                        playTurn(secondPlayer, deck, scanner, currentTarget);
                    }

                    currentPlayer.addToCumulativeScore(currentPlayer.getScore());
                    secondPlayer.addToCumulativeScore(secondPlayer.getScore());

                    if (currentPlayer.getTotal() < currentTarget
                            && secondPlayer.getTotal() < currentTarget) {

                        currentTarget = currentTarget
                                + RuleConfig.Undershoot;

                        System.out.println("Both players undershot!");
                        System.out.println("Target increased to: " + currentTarget);

                    } else if (currentPlayer.getTotal() > currentTarget
                            && secondPlayer.getTotal() > currentTarget) {

                        currentTarget = currentTarget
                                - RuleConfig.Overshoot;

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
                            + " | Match Total: " + secondPlayer.getCumulativeScore());

                    System.out.println();

                    if (currentPlayer.getScore() < secondPlayer.getScore()) {
                        System.out.println(currentPlayer.getName() + " wins Round " + round + "!");
                    } else if (secondPlayer.getScore() < currentPlayer.getScore()) {
                        System.out.println(secondPlayer.getName() + " wins Round " + round + "!");
                    } else {
                        System.out.println("Round " + round + " is a tie!");
                    }
                }


                System.out.println();
                System.out.println("========== FINAL MATCH RESULTS ==========");

                System.out.println(player1.getName() + " - Total Score: " + player1.getCumulativeScore());
                System.out.println(player2.getName() + " - Total Score: " + player2.getCumulativeScore());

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

                String player1Result;
                String player2Result;

                if (player1.getCumulativeScore() < player2.getCumulativeScore()) {
                    player1Result = "WIN";
                    player2Result = "LOSS";
                } else if (player2.getCumulativeScore() < player1.getCumulativeScore()) {
                    player1Result = "LOSS";
                    player2Result = "WIN";
                } else {
                    player1Result = "DRAW";
                    player2Result = "DRAW";
                }

                matchRecords.add(new MatchRecord(
                        player1.getName(),
                        player2.getName(),
                        player1.getCumulativeScore(),
                        player2.getCumulativeScore(),
                        player1Result
                ));

                if (!player2IsBot) {
                    matchRecords.add(new MatchRecord(
                            player2.getName(),
                            player1.getName(),
                            player2.getCumulativeScore(),
                            player1.getCumulativeScore(),
                            player2Result
                    ));
                }


                System.out.println(player1.getName() + " wins recorded: " + player1.getWins());
                System.out.println(player2.getName() + " wins recorded: " + player2.getWins());

            } else if (choice == 2) {

                displayLeaderboard(players);

            } else if (choice == 3) {

                searchPlayerHistory(players, scanner);

            } else if (choice == 4) {

                comparePlayerRecords(players, scanner);

            } else if (choice == 5) {

                searchPlayersByWins(players, scanner);

            } else if (choice == 6) {

                runSimulations(random, scanner);

            } else if (choice == 7) {

                displayPlayerStatistics(players, scanner);

            } else if (choice == 8) {

                displayPlayerAchievements(players, scanner);

            } else if (choice == 9) {

                displayPlayerMatchHistory(players, matchRecords, scanner);

            } else if (choice == 10) {

                System.out.println("Thanks for playing Payload Pursuit!");

            } else {

                System.out.println("Invalid choice. Please select 1-10.");
            }
        }

        scanner.close();
    }

    public static void playTurn(Player player, Deck deck,
                                Scanner scanner, int target) {

        System.out.println();
        System.out.println("--- " + player.getName() + "'s Turn ---");

        int maxCards = deck.getRemainingCards();
        int guess = 0;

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

        } while (guess < 1 || guess > maxCards);

        playTurn(player, deck, target, guess);
    }

    public static void playTurn(Player player, Deck deck, int target, int guess) {

        player.setGuess(guess);

        int total = 0;
        int aceCount = 0;
        Card[] drawnCards = new Card[guess];

        for (int i = 0; i < guess; i++) {

            Card card = deck.drawCard();
            drawnCards[i] = card;

            total = total + card.getValue();

            if (card.isAce()) {
                aceCount++;
            }
        }
        //Ace Optimisation
        int originalTotal = total;
        int bestTotal = total;
        int bestScore;

        if (total < target) {
            bestScore = target - total;
        } else if (total > target) {
            bestScore = (total - target) * RuleConfig.OvershootMultiplier;
        } else {
            bestScore = RuleConfig.PerfectBonus;
        }

        for (int i = 1; i <= aceCount; i++) {

            int possibleTotal = total - (i * 10);
            int possibleScore;

            if (possibleTotal < target) {
                possibleScore = target - possibleTotal;
            } else if (possibleTotal > target) {
                possibleScore = (possibleTotal - target)
                        * RuleConfig.OvershootMultiplier;
            } else {
                possibleScore = RuleConfig.PerfectBonus;
            }

            if (possibleScore < bestScore) {
                bestScore = possibleScore;
                bestTotal = possibleTotal;
            }
        }

        total = bestTotal;
        int acesChanged = (originalTotal - total) / 10;

        for (int i = 0; i < drawnCards.length; i++) {

            Card card = drawnCards[i];
            int cardValue = card.getValue();

            if (card.isAce() && acesChanged > 0) {
                cardValue = 1;
                acesChanged--;
            }

            System.out.println(card + " - Value: " + cardValue);
        }

        player.setTotal(total);
        int score;

        if (total < target) {
            score = target - total;
        } else if (total > target) {
            score = (total - target) * RuleConfig.OvershootMultiplier;
        } else {
            score = RuleConfig.PerfectBonus;
        }

        player.setScore(score);

        System.out.println();
        System.out.println("Card Total: " + player.getTotal());
        System.out.println("Round Score: " + player.getScore());
    }

    public static void displayLeaderboard(PlayerList playerList) {

        System.out.println();
        System.out.println("========== LEADERBOARD ==========");

        int playerCount = playerList.getSize();

        if (playerCount == 0) {
            System.out.println("No player records found.");
            return;
        }


        //Bubble sort
        Player[] leaderboard = playerList.toArray();
        for (int i = 0; i < playerCount - 1; i++) {

            for (int j = 0; j < playerCount - 1 - i; j++) {

                if (leaderboard[j].getWins() < leaderboard[j + 1].getWins()) {

                    Player temp = leaderboard[j];
                    leaderboard[j] = leaderboard[j + 1];
                    leaderboard[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < playerCount; i++) {
            System.out.println(leaderboard[i].getName()
                    + " - Wins: " + leaderboard[i].getWins());
        }
    }

    public static void searchPlayerHistory(PlayerList playerList, Scanner scanner) {

        System.out.println();
        System.out.println("========== PLAYER HISTORY ==========");

        System.out.print("Enter the player's name to search: ");
        String name = scanner.nextLine().trim();

        Player player = playerList.findPlayer(name);

        if (player == null) {
            System.out.println("Player not found.");
        } else {
            System.out.println("Player: " + player.getName());
            System.out.println("Total Match Wins: " + player.getWins());
            System.out.println("Matches Played: " + player.getMatchesPlayed());
        }
    }

    public static double calculateWinPercentage(Player player) {

        if (player.getMatchesPlayed() == 0) {
            return 0;
        }

        return (double) player.getWins() / player.getMatchesPlayed() * 100;
    }

    public static void comparePlayers(Player player1, Player player2) {

        double winPct1 = calculateWinPercentage(player1);
        double winPct2 = calculateWinPercentage(player2);

        System.out.println();
        System.out.println("========== PLAYER COMPARISON ==========");

        System.out.printf("%-15s %-15s %-15s%n", "", player1.getName(), player2.getName());
        System.out.printf("%-15s %-15d %-15d%n", "Matches Played:",
                player1.getMatchesPlayed(), player2.getMatchesPlayed());
        System.out.printf("%-15s %-15d %-15d%n", "Total Wins:",
                player1.getWins(), player2.getWins());
        System.out.printf("%-15s %-15s %-15s%n", "Win Percentage:",
                String.format("%.1f%%", winPct1),
                String.format("%.1f%%", winPct2));

        System.out.println();

        if (winPct1 > winPct2) {
            System.out.println(player1.getName() + " has the better win rate!");
        } else if (winPct2 > winPct1) {
            System.out.println(player2.getName() + " has the better win rate!");
        } else {
            System.out.println("Both players have the same win rate!");
        }
    }

    public static void comparePlayerRecords(PlayerList playerList, Scanner scanner) {

        System.out.print("Enter the first player's name: ");
        String name1 = scanner.nextLine().trim();

        System.out.print("Enter the second player's name: ");
        String name2 = scanner.nextLine().trim();

        Player player1 = playerList.findPlayer(name1);
        Player player2 = playerList.findPlayer(name2);

        if (player1 == null || player2 == null) {
            System.out.println("One or both players could not be found.");
            return;
        }

        comparePlayers(player1, player2);
    }

    public static void searchPlayersByWins(PlayerList playerList, Scanner scanner) {

        int minimumWins = -1;

        while (minimumWins < 0) {

            System.out.print("Enter the minimum number of wins to search for: ");

            if (scanner.hasNextInt()) {
                minimumWins = scanner.nextInt();

                if (minimumWins < 0) {
                    System.out.println("The number cannot be negative.");
                }

            } else {
                System.out.println("Please enter a whole number.");
                scanner.next();
            }
        }

        scanner.nextLine();

        System.out.println();
        System.out.println("Players with more than " + minimumWins + " wins:");
        boolean found = false;
        Player[] players = playerList.toArray();

        for (int i = 0; i < players.length; i++) {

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

    public static String generateBotName(Random random) {

        int botNumber = random.nextInt(10) + 1;

        return "BotPlayer" + botNumber;
    }

    public static int generateBotGuess(Random random) {

        return random.nextInt(RuleConfig.BotMaxGuess - RuleConfig.BotMinGuess + 1) + RuleConfig.BotMinGuess;
    }

    public static int generateSecondBotGuess(int firstBotGuess) {

        return firstBotGuess + RuleConfig.BotSecondOffset;
    }

    public static void playBotTurn(Player botPlayer, Deck deck,
                                   Random random, int target) {

        int botGuess = generateBotGuess(random);

        System.out.println();
        System.out.println("--- " + botPlayer.getName() + "'s Turn ---");
        System.out.println(botPlayer.getName() + " chooses to draw "
                + botGuess + " cards.");

        playTurn(botPlayer, deck, target, botGuess);
    }

    public static void playSecondBotTurn(Player botPlayer, Deck deck,
                                         int target, int firstBotGuess) {

        int botGuess = generateSecondBotGuess(firstBotGuess);

        System.out.println();
        System.out.println("--- " + botPlayer.getName() + "'s Turn ---");
        System.out.println(botPlayer.getName() + " chooses to draw "
                + botGuess + " cards.");

        playTurn(botPlayer, deck, target, botGuess);
    }

    public static void playBotRound(Player firstBot, Player secondBot,
                                    Random random, int target) {

        Deck deck = new Deck();
        deck.shuffle();

        int firstBotGuess = generateBotGuess(random);

        System.out.println();
        System.out.println("========== SIMULATED ROUND ==========");

        System.out.println(firstBot.getName() + " chooses to draw "
                + firstBotGuess + " cards.");

        playTurn(firstBot, deck, target, firstBotGuess);

        playSecondBotTurn(secondBot, deck, target, firstBotGuess);
    }

    public static void playBotMatch(Player bot1, Player bot2, Random random) {

        int currentTarget = RuleConfig.Target;

        bot1.resetMatchStats();
        bot2.resetMatchStats();

        System.out.println();
        System.out.println("========== BOT SIMULATION ==========");
        System.out.println(bot1.getName() + " vs " + bot2.getName());

        int firstBotIndex = random.nextInt(2);

        for (int round = 1; round <= RuleConfig.MatchRounds; round++) {

            System.out.println();
            System.out.println("========== ROUND " + round + " ==========");

            Player firstBot;
            Player secondBot;

            if ((firstBotIndex + round - 1) % 2 == 0) {
                firstBot = bot1;
                secondBot = bot2;
            } else {
                firstBot = bot2;
                secondBot = bot1;
            }

            System.out.println(firstBot.getName() + " goes first!");

            playBotRound(firstBot, secondBot, random, currentTarget);

            bot1.addToCumulativeScore(bot1.getScore());
            bot2.addToCumulativeScore(bot2.getScore());

            if (bot1.getTotal() < currentTarget
                    && bot2.getTotal() < currentTarget) {

                currentTarget += RuleConfig.Undershoot;

            } else if (bot1.getTotal() > currentTarget
                    && bot2.getTotal() > currentTarget) {

                currentTarget -= RuleConfig.Overshoot;
            }

            System.out.println("Target for next round: " + currentTarget);
            System.out.println(bot1.getName() + " cumulative score: "
                    + bot1.getCumulativeScore());
            System.out.println(bot2.getName() + " cumulative score: "
                    + bot2.getCumulativeScore());
        }

        System.out.println();
        System.out.println("========== SIMULATION RESULT ==========");

        System.out.println(bot1.getName() + ": " + bot1.getCumulativeScore());
        System.out.println(bot2.getName() + ": " + bot2.getCumulativeScore());

        if (bot1.getCumulativeScore() < bot2.getCumulativeScore()) {
            bot1.addWin();
            System.out.println(bot1.getName() + " wins!");

        } else if (bot2.getCumulativeScore() < bot1.getCumulativeScore()) {
            bot2.addWin();
            System.out.println(bot2.getName() + " wins!");

        } else {
            System.out.println("The match is a draw!");
        }

        bot1.addMatchPlayed();
        bot2.addMatchPlayed();
    }

    public static void runSimulations(Random random, Scanner scanner) {

        System.out.print("How many simulation matches would you like to run? ");

        int numberOfMatches = 0;

        while (numberOfMatches <= 0) {

            System.out.print("Please enter a number greater than 0: ");

            if (scanner.hasNextInt()) {
                numberOfMatches = scanner.nextInt();

                if (numberOfMatches <= 0) {
                    System.out.println("The number must be greater than 0.");
                }

            } else {
                System.out.println("Please enter a valid whole number.");
                scanner.next();
            }
        }

        scanner.nextLine();

        for (int i = 1; i <= numberOfMatches; i++) {

            System.out.println();
            System.out.println("========== SIMULATION "
                    + i + " OF " + numberOfMatches + " ==========");

            Player bot1 = new Player(generateBotName(random));
            Player bot2 = new Player(generateBotName(random));

            while (bot1.getName().equalsIgnoreCase(bot2.getName())) {
                bot2 = new Player(generateBotName(random));
            }

            playBotMatch(bot1, bot2, random);
        }

        System.out.println();
        System.out.println("All simulations completed!");


    }

    public static void displayPlayerStatistics(PlayerList playerList, Scanner scanner) {

        System.out.println("\n===== PLAYER STATISTICS =====");
        System.out.print("Enter player name: ");
        String name = scanner.nextLine();

        Player player = playerList.findPlayer(name);

        if (player == null) {
            System.out.println("Player not found.");
            return;
        }

        int matchesPlayed = player.getMatchesPlayed();
        int totalWins = player.getWins();
        int totalLosses = matchesPlayed - totalWins;

        double winPercentage = 0;

        if (matchesPlayed > 0) {
            winPercentage = (double) totalWins / matchesPlayed * 100;
        }

        System.out.println("\nStatistics for: " + player.getName());
        System.out.println("Matches Played: " + matchesPlayed);
        System.out.println("Total Wins: " + totalWins);
        System.out.println("Total Losses: " + totalLosses);
        System.out.printf("Win Percentage: %.1f%%%n", winPercentage);

        System.out.println("==============================");
    }


    public static void displayPlayerAchievements(PlayerList playerList, Scanner scanner) {

        System.out.println("\n===== PLAYER ACHIEVEMENTS =====");
        System.out.print("Enter player name: ");

        String name = scanner.nextLine();

        Player player = playerList.findPlayer(name);

        if (player == null) {
            System.out.println("Player not found.");
            return;
        }

        int wins = player.getWins();
        int matches = player.getMatchesPlayed();

        System.out.println("\nAchievements for: " + player.getName());

        if (wins >= 1) {
            System.out.println("[UNLOCKED] First Victory");
        } else {
            System.out.println("[LOCKED] First Victory - Win 1 match");
        }

        if (matches >= 10) {
            System.out.println("[UNLOCKED] Regular Player");
        } else {
            System.out.println("[LOCKED] Regular Player - Play 10 matches");
        }

        if (wins >= 5) {
            System.out.println("[UNLOCKED] Five Victories");
        } else {
            System.out.println("[LOCKED] Five Victories - Win 5 matches");
        }


        if (matches >= 25) {
            System.out.println("[UNLOCKED] Veteran");
        } else {
            System.out.println("[LOCKED] Veteran - Play 25 matches");
        }

        System.out.println("===============================");
    }

    public static void displayPlayerMatchHistory(PlayerList playerList,
                                                 MatchRecordList matchRecords,
                                                 Scanner scanner) {

        System.out.println("\n===== PLAYER MATCH HISTORY =====");
        System.out.print("Enter player name: ");
        String name = scanner.nextLine();

        Player player = playerList.findPlayer(name);

        if (player == null) {
            System.out.println("Player not found.");
            return;
        }

        MatchRecord[] records = matchRecords.toArray();
        boolean found = false;

        System.out.println("\nMatch history for: " + player.getName());

        for (MatchRecord record : records) {

            if (record.getPlayerName().equalsIgnoreCase(player.getName())) {

                found = true;

                System.out.println("------------------------------");
                System.out.println("Opponent: " + record.getOpponentName());
                System.out.println("Your Score: " + record.getPlayerScore());
                System.out.println("Opponent Score: " + record.getOpponentScore());
                System.out.println("Result: " + record.getResult());
            }
        }

        if (!found) {
            System.out.println("No match history found for this player.");
        }

        System.out.println("==============================");
    }
}
