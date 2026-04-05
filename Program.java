public class Program {
    public static void main(String[] args) {

        CardLinkedList list = new CardLinkedList();

        list.add(new Card(1, "Spades"));
        list.add(new Card(2, "Hearts"));
        list.add(new Card(3, "Clubs"));

        System.out.println("List:");
        list.print();

        System.out.println("Length: " + list.getLength());

        System.out.println("Has 2 of Hearts: " + 
            list.hasCard(new Card(2, "Hearts")));

        list.remove(new Card(2, "Hearts"));

        System.out.println("After remove:");
        list.print();

        System.out.println("Card at index 0: " + 
            list.getCardAt(0).print());
    }
}