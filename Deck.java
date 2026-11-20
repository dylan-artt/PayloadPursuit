
import java.util.Random;

public class Deck {

    private Card[] cards;
    private int nextCard;

    public Deck() {

        cards = new Card[52];
        nextCard = 0;

        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};

        String[] ranks = {
                "Ace", "2", "3", "4", "5", "6", "7",
                "8", "9", "10", "Jack", "Queen", "King"
        };

        int index = 0;

        for (int i = 0; i < suits.length; i++) {
            for (int j = 0; j < ranks.length; j++) {

                cards[index] = new Card(ranks[j], suits[i]);
                index++;

            }
        }
    }

    public void shuffle() {

        Random random = new Random();

        for (int i = cards.length - 1; i > 0; i--) {

            int randomIndex = random.nextInt(i + 1);

            Card temp = cards[i];
            cards[i] = cards[randomIndex];
            cards[randomIndex] = temp;

        }

        nextCard = 0;
    }

    public Card drawCard() {

        if (nextCard >= cards.length) {
            return null;
        }

        Card drawnCard = cards[nextCard];
        nextCard++;

        return drawnCard;
    }

    public int getRemainingCards() {
        return cards.length - nextCard;
    }
}
