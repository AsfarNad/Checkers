class Node {
    Piece color; 
    Node next;
    Node prev;

    Node(Piece color) {
        this.color = color;
        next = null;
        prev = null;
    }
}

public class CapturedList {
    private Node head;
    private Node tail;

    public CapturedList() {
        head = null;
        tail = null;
    }

    public void add(Piece color) {
        Node newNode = new Node(color);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }


    public int count(int player) {
    Node temp = head;
    int count = 0;
    while (temp != null) {
        if (temp.color.getPlayer() == player) {
            count++;
        }
        temp = temp.next;
    }
    return count;
}


    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.color + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

