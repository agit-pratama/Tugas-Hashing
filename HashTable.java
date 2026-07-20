class Node {
    int key;
    String value;
    Node next;

    Node(int key, String value) {
        this.key = key;
        this.value = value;
        this.next = null;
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
        } else {
            Node temp = table[index];
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    public String search(int key) {
        int index = hash(key);
        Node temp = table[index];

        while (temp != null) {
            if (temp.key == key) {
                return temp.value;
            }
            temp = temp.next;
        }

        return "Tidak ditemukan";
    }

    public void remove(int key) {
        int index = hash(key);
        Node temp = table[index];
        Node prev = null;

        while (temp != null) {
            if (temp.key == key) {
                if (prev == null) {
                    table[index] = temp.next;
                } else {
                    prev.next = temp.next;
                }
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

        // Data sesuai soal
        ht.insert(43, "43");
        ht.insert(22, "22");
        ht.insert(1, "1");
        ht.insert(12, "12");
        ht.insert(34, "34");
        ht.insert(56, "56");
        ht.insert(77, "77");
        ht.insert(88, "88");

        System.out.println("=== Hash Table Awal ===");
        ht.display();

        System.out.println("\nHasil Search Key 56:");
        System.out.println(ht.search(56));

        System.out.println("\nMenghapus Key 22...");
        ht.remove(22);

        System.out.println("\n=== Hash Table Setelah Remove ===");
        ht.display();
    }
}
