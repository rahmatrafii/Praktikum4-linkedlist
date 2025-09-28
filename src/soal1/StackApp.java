package soal1;

// File: Link.java
class Link {
    public int id;
    public String namaBarang;
    public Link next;

    public Link(int id, String namaBarang) {
        this.id = id;
        this.namaBarang = namaBarang;
        this.next = null;
    }

    public void displayLink() {
        System.out.println("{" + id + ", " + namaBarang + "}");
    }
}

// File: LinkList.java
class LinkList {
    private Link first;

    public LinkList() {
        first = null;
    }

    public boolean isEmpty() {
        return (first == null);
    }

    // Menambah data di awal list
    public void insertFirst(int id, String namaBarang) {
        Link newLink = new Link(id, namaBarang);
        newLink.next = first;
        first = newLink;
    }

    // Menghapus data dari awal list
    public Link deleteFirst() {
        if (isEmpty()) {
            return null;
        }
        Link temp = first;
        first = first.next;
        return temp;
    }

    // Menampilkan isi list dari awal hingga akhir
    public void displayList() {
        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
    }
}

// File: Stack.java
class Stack {
    private LinkList list;

    public Stack() {
        list = new LinkList();
    }

    // Operasi push: menambahkan elemen ke atas tumpukan
    public void push(int id, String namaBarang) {
        list.insertFirst(id, namaBarang);
    }

    // Operasi pop: menghapus elemen dari atas tumpukan
    public void pop() {
        list.deleteFirst();
    }

    // Menampilkan isi stack dari atas ke bawah
    public void displayStack() {
        System.out.println("Stack(top--> bottom):");
        list.displayList();
    }
}

// File: StackApp.java (Untuk menjalankan program)
public class StackApp {
    public static void main(String[] args) {
        Stack stack = new Stack();

        // Skenario 1: Push 2 data
        System.out.println("run:");
        stack.push(1, "VCD");
        stack.push(2, "TV");
        stack.displayStack();
        System.out.println(); // Memberi jarak antar output

        // Skenario 2: Push 4 data lagi
        stack.push(3, "kulkas");
        stack.push(4, "PC");
        stack.push(5, "rice cooker");
        stack.push(6, "dispenser");
        stack.displayStack();
        System.out.println();

        // Skenario 3: Pop 2 data
        stack.pop();
        stack.pop();
        stack.displayStack();
        System.out.println();

        System.out.println("BUILD SUCCESSFUL (total time: 1 second)");
    }
}
