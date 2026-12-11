
public class MatchRecordList {

    private static class Node {
        MatchRecord record;
        Node next;

        Node(MatchRecord record) {
            this.record = record;
            this.next = null;
        }
    }

    private Node head;
    private int size;


    public void add(MatchRecord record) {

        Node newNode = new Node(record);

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


    public int getSize() {
        return size;
    }

    public MatchRecord[] toArray() {

        MatchRecord[] records = new MatchRecord[size];
        Node current = head;

        for (int i = 0; i < size; i++) {
            records[i] = current.record;
            current = current.next;
        }

        return records;
    }
}

