public class PlayerList {

    private static class Node {
        Player player;
        Node next;

        Node(Player player) {
            this.player = player;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public void add(Player player) {

        Node newNode = new Node(player);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        size++;
    }

    public Player findPlayer(String name) {

        Node current = head;

        while (current != null) {

            if (current.player.getName().equalsIgnoreCase(name)) {
                return current.player;
            }

            current = current.next;
        }

        return null;
    }


    public int getSize() {
        return size;
    }


    public Player[] toArray() {

        Player[] players = new Player[size];
        Node current = head;

        for (int i = 0; i < size; i++) {
            players[i] = current.player;
            current = current.next;
        }

        return players;
    }
}
