/**
 * A linked list implementation that stores Card objects.
 */
public class CardLinkedList {

    private Node head;

    private class Node {
        private Card card;
        private Node next;

        public Node(Card card) {
            this.card = card;
            this.next = null;
        }
    }

    /**
     * Checks if the linked list is empty.
     */
    public boolean isEmpty() {
        return head == null;
    }

    /**
     * Returns the number of nodes in the linked list.
     */
    public int getLength() {
        Node current = head;
        int count = 0;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    /**
     * Returns true if the list contains the given card.
     */
    public boolean hasCard(Card c) {
        Node current = head;
        while (current != null) {
            if (current.card.equals(c)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Returns the card at a specific index.
     * Returns null if the index is invalid.
     */
    public Card getCardAt(int i) {
        if (i < 0) {
            return null;
        }
        Node current = head;
        int count = 0;
        while (current != null) {
            if (count == i) {
                return current.card;
            }
            count++;
            current = current.next;
        }
        return null;
    }

    /**
     * Adds a card to the head of the linked list.
     */
    public void add(Card c) {
        Node newNode = new Node(c);
        newNode.next = head;
        head = newNode;
    }
    /**
     * Removes first matching card node, if it exists.
     */
    public void remove(Card c) {
        Node current = head;
        Node previous = null;

        while (current != null) {
            if (current.card.equals(c)) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    /**
     * Prints all cards in the linked list.
     */
    public void print() {
        Node current = head;

        while (current != null) {
            System.out.print(current.card.print());
            if (current.next != null) {
                System.out.print(", ");
            }
            current = current.next;
        }
        System.out.println();
    }
    
    /**
     * Attempts to play the first valid card from this list onto the pile.
     * A card is valid if it satisfies Card.isValidPlay() with the pile's top card.
     * @param pile the pile of played cards
     * @return true if a card was played, false otherwise
     */
    public boolean play(CardLinkedList pile) {
        if (this.isEmpty() || pile.isEmpty()) {
            return false;
        }

        Card topCard = pile.getCardAt(0);
        Node current = head;

        while (current != null) {
            if (current.card.isValidPlay(topCard)) {
                Card playedCard = current.card;
                this.remove(playedCard);
                pile.add(playedCard);
                return true;
            }
            current = current.next;
        }
        return false;
    }
}