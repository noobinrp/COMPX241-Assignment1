/**
 * Represents a playing card with a number and a suit.
 */
public class Card {
    private int number;
    private String suit;

    /**
     * Constructs a Card with a given number and suit.
     */
    public Card(int number, String suit) {
        this.number = number;
        this.suit = suit;
    }   

    /**
     * Returns the number of the card.
     */
    public int getNumber() {
        return number;
    }

    /**
     * Returns the suit of the card.
     */
    public String getSuit() {
        return suit;
    }

    /**
     * Returns a string representation of the card.
     */
    public String print() {
        return number + " of " + suit;
    }

    /**
     * Checks if two cards are equal based on number and suit.
     */
    @Override
    public boolean equals(Object o){
        if (o == this)
            return true;
        if (!(o instanceof Card)) return false;
        Card other = (Card) o;
        return this.number == other.number &&
               this.suit.equals(other.suit);
    }

    /**
     * Checks if this card can be played on top of another card based on the game rules.
     * A card can be played if it has the same suit or a number one higher or lower than the other card.
     * @param c the card to compare against
     * @return true if this card can be played on top of c, false otherwise
     */
    public boolean isValidPlay(Card c) {
        if (c == null) {
            return false;
        }

        return this.suit.equals(c.suit) || 
        this.number == c.number + 1 || this.number == c.number - 1   ;
    }
}