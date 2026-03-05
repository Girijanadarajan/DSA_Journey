

public class Node {
    public int data;      // The value
    public Node ptr;     // Reference to the next node (null by default)

    // Constructor to initialize the node
    public Node(int data) {
        this.data = data;
        this.ptr = null;
    }


    public static void main(String args[]) {
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        first.ptr = second;
        second.ptr = third;
        Printlist(first);

    }

    public static void Printlist(Node first) {
        Node current = first;
        while (current != null) {
            System.out.print(current.data + "-->");
            current = current.ptr;
        }
        System.out.println("null");
    }

}