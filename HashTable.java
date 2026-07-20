class Node {
    int key;
    String value;
    Node next;

    Node(int key, String value) {
        this.key = key;
        this.value = value;
    }
}

public class HashTable {
    private Node[] table = new Node[10];

    private int hash(int key) {
        return key % table.length;
    }

    public void insert(int key, String value) {
        int index = hash(key);
        Node newNode = new Node(key, value);

        if (table[index] == null) {
            table[index] = newNode;
            return;
        }

        Node temp = table[index];
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    public String search(int key) {
        int index = hash(key);
        Node temp = table[index];

        while (temp != null) {
            if (temp.key == key) return temp.value;
            temp = temp.next;
        }
        return "Tidak ditemukan";
    }

    public void remove(int key) {
        int index = hash(key);
        Node temp = table[index], prev = null;

        while (temp != null) {
            if (temp.key == key) {
                if (prev == null) table[index] = temp.next;
                else prev.next = temp.next;
                return;
            }
            prev = temp;
            temp = temp.next;
        }
    }

    public void display() {
        for (int i = 0; i < table.length; i++) {
            System.out.print(i + ": ");
            Node temp = table[i];
            while (temp != null) {
                System.out.print("(" + temp.key + "," + temp.value + ") -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    public static void main(String[] args) {
        HashTable ht = new HashTable();
        ht.insert(1, "Satu");
        ht.insert(11, "Sebelas");
        ht.insert(21, "Dua Puluh Satu");

        ht.display();
        System.out.println(ht.search(11));
        ht.remove(11);
        ht.display();
    }
}
