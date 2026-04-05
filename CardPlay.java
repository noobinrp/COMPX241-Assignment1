import java.util.ArrayList;
import java.util.Collections;

/**
 * Main class to simulate a simple card game using linked lists.
 */
public class CardPlay {
    /**
     * Entry point of the program. Sets up the game, runs it, and prints results.
     */
    public static void main(String[] args) {
        CardLinkedList pile = new CardLinkedList();
        CardLinkedList deck = new CardLinkedList();
        CardLinkedList[] players = new CardLinkedList[4];
        
        // Initialize players.
        for (int i = 0; i < 4; i++) {
            players[i] = new CardLinkedList();
        }

        // Build and shuffle the deck.
        buildDeck(deck);
        shuffle(deck);

        // Deal 5 cards to each player.
        for (int i = 0; i < 5; i++) {
            for (int p = 0; p < 4; p++) {
                if (!deck.isEmpty()) {
                    Card card = deck.getCardAt(0);
                    deck.remove(card);
                    players[p].add(card);
                }              
            }
        }

        // Start the pile with one card.
        if (!deck.isEmpty()) {
            Card firstCard = deck.getCardAt(0);
            deck.remove(firstCard);
            pile.add(firstCard);
        }

        int currentPlayer = 0;

        // Main game loop.
        while (!gameOver(deck, players)) {
            boolean played = players[currentPlayer].play(pile);

            //Draw a card if the player couldn't play and the deck isn't empty.
            if (!played && !deck.isEmpty()) {
                Card drawnCard = deck.getCardAt(0);
                deck.remove(drawnCard);
                players[currentPlayer].add(drawnCard);
            }

            // Move to the next player.
            currentPlayer = (currentPlayer + 1) % players.length;
        }

        // Game over, print results.
        System.out.println("Final pile:");
        pile.print();

        printFinalHands(players);
        printWinner(players);

    }

    /**
     * Builds a standard deck of 52 cards.
     * @param deck The linked list to store cards.
     */
    public static void buildDeck(CardLinkedList deck) {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        
        for (String suit : suits) {
            for (int number = 1; number <= 13; number++) {
                deck.add(new Card(number, suit));
            }
        }
    }

    /**
     * Shuffles the cards in the deck.
     * @param deck The linked list containing the cards.
     */
    public static void shuffle(CardLinkedList deck) {
        ArrayList<Card> temp = new ArrayList<>();
        
        // Move cards to list for shuffling. 
        while (!deck.isEmpty()) {
            Card c = deck.getCardAt(0);
            deck.remove(c);
            temp.add(c);
        }
        // Shuffle the list.
        Collections.shuffle(temp);

        // Move cards back to deck after shuffling.
        for (Card c : temp) {
            deck.add(c);
        }
    }

    /**
     * Checks if the game is over based on the deck and players' hands.
     * @param deck The deck of cards.
     * @param players The array of player hands.
     * @return true if the game is over, false otherwise.
     */
    public static boolean gameOver (CardLinkedList deck, CardLinkedList[] players){
        if(deck.isEmpty()) {
            return true;
        }
        for (int i = 0; i < players.length; i++) {
            if (players[i].isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Prints the remaining cards in each player's hand.
     * @param players all players in the game.
     */
    public static void printFinalHands(CardLinkedList[] players) {
        System.out.println("Final hands:");
        
        for (int i = 0; i < players.length; i++) {
            System.out.println("Player " + (i + 1) + ":");
            players[i].print();
        }
    }

    /**
     * Finds and prints the player(s) with the fewest cards.
     * @param players all players in the game.
     */
    public static void printWinner(CardLinkedList[] players) {
        int minCards = players[0].getLength();

        // Find the minimum number of cards.
        for (int i = 1; i < players.length; i++) {
            if (players[i].getLength() < minCards) {
                minCards = players[i].getLength();
            }
        }

        // Print all winners.
        for (int i = 0; i < players.length; i++) {
            if (players[i].getLength() == minCards) {
                System.out.println("WINNER! Player " + (i + 1));
            }
        }
    }
}
        
            
     