package h2;

public class SimpleList {
    public Node head; // Kopfknoten

    public SimpleList() {
        head = new Node(Integer.MIN_VALUE); // Dummywert
        head.next = null;
    }

    // erster "echter" Knoten (oder null)
    public Node getFirst() {
        return head.next;
    }

    // letzter Knoten (oder null, falls leer)
    public Node getLast() {
        Node cur = head.next;
        if (cur == null) return null;

        while (cur.next != null) {
            cur = cur.next;
        }
        return cur;
    }

    // newValue ans Ende anhängen
    public void append(int newValue) {
        Node newNode = new Node(newValue);

        Node cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = newNode;
    }

    // erstes Vorkommen suchen
    public Node findFirst(int value) {
        Node cur = head.next;
        while (cur != null) {
            if (cur.value == value) return cur;
            cur = cur.next;
        }
        return null;
    }

    // hinter erstem Knoten mit preValue einfügen
    public boolean insertAfter(int preValue, int newValue) {
        Node pre = findFirst(preValue);
        if (pre == null) return false;

        Node newNode = new Node(newValue);
        newNode.next = pre.next;
        pre.next = newNode;
        return true;
    }

    // erstes Vorkommen löschen (Kopfknoten wird nie gelöscht)
    public boolean delete(int value) {
        Node prev = head;
        Node cur = head.next;

        while (cur != null) {
            if (cur.value == value) {
                prev.next = cur.next;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }
}
