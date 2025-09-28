package soal2;

// File: Link.java
// Mendefinisikan node untuk menyimpan data mahasiswa (nim dan nama)
class Link {
    public long nim; // Menggunakan long untuk menampung NIM yang panjang
    public String nama;
    public Link next;
    public Link previous;

    public Link(long nim, String nama) {
        this.nim = nim;
        this.nama = nama;
    }

    public void displayLink() {
        // Mencetak nim dan nama sesuai format output di soal
        System.out.println(nim + " " + nama);
    }
}

// File: DoublyLinkList.java
// Kelas dasar yang dimodifikasi untuk menangani data mahasiswa
class DoublyLinkList {
    private Link first;
    private Link last;

    public DoublyLinkList() {
        first = null;
        last = null;
    }

    public boolean isEmpty() {
        return first == null;
    }

    // Method yang dibutuhkan untuk Queue (remove)
    public Link deleteFirst() {
        if (isEmpty()) {
            return null;
        }
        Link temp = first;
        if (first.next == null) { // Jika hanya ada satu item
            last = null;
        } else {
            first.next.previous = null;
        }
        first = first.next;
        return temp;
    }

    // Method yang dibutuhkan untuk Queue (insert)
    public void insertLast(long nim, String nama) {
        Link newLink = new Link(nim, nama);
        if (isEmpty()) {
            first = newLink;
        } else {
            last.next = newLink;
            newLink.previous = last;
        }
        last = newLink;
    }

    // Menampilkan isi list dari depan ke belakang
    public void displayList() {
        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
    }
}

// File: Queue.java
// Implementasi Queue menggunakan DoublyLinkList
class Queue {
    private DoublyLinkList list;

    public Queue() {
        list = new DoublyLinkList();
    }

    // Menambahkan data ke akhir antrean (rear)
    public void insert(long nim, String nama) {
        list.insertLast(nim, nama);
    }

    // Menghapus data dari awal antrean (front)
    public void remove() {
        list.deleteFirst();
    }

    // Menampilkan isi antrean
    public void displayQueue() {
        System.out.println("Queue (front-->rear):");
        list.displayList();
    }
}

// File: QueueApp.java
// Kelas utama untuk menjalankan program
public class QueueApp {
    public static void main(String[] args) {
        Queue queue = new Queue();

        // Skenario 1: Insert 2 data
        System.out.println("run:");
        queue.insert(1665100, "Dee");
        queue.insert(1665200, "Deaja");
        queue.displayQueue();
        System.out.println(); // Spasi antar output

        // Skenario 2: Insert 3 data lagi
        queue.insert(1665300, "Ami");
        queue.insert(1665400, "Haya");
        queue.insert(1665500, "Yati");
        queue.displayQueue();
        System.out.println();

        // Skenario 3: Remove 2 data
        queue.remove(); // Menghapus Dee (1665100)
        queue.remove(); // Menghapus Deaja (1665200)
        queue.displayQueue();
        System.out.println();

        System.out.println("BUILD SUCCESSFUL (total time: 2 seconds)");
    }
}
