package LinkedList;



class LinkedList {
    private Link first;

    public LinkedList() {
        first = null;
    }

    public boolean isEmpty() {
        return (first == null);
    }

    public void insertFirst(int Data) {
        Link newLink = new Link(Data);
        newLink.next = first;
        first = newLink;
    }

    public Link deleteFirst() {
        Link temp = first;
        first = first.next;
        return temp;
    }

    public Link find(int key) {
        Link current = first;
        while (current.Data != key) {
            if (current.next == null) {
                return null;
            } else {
                current = current.next;
            }
        }
        return current;
    }

    public Link delete(int key) {
        Link current = first;
        Link previous = first;

        while (current.Data != key) {
            if (current.next == null) {
                return null; // Tidak ditemukan
            } else {
                previous = current;
                current = current.next;
            }
        }

        // Kesalahan 2 & 3: Logika penghapusan dan penempatan return
        if (current == first) {
            // Jika yang dihapus adalah elemen pertama
            first = first.next;
        } else {
            // Jika yang dihapus bukan elemen pertama
            previous.next = current.next;
        }
        return current; // Return statement harus di dalam method
    }

    public void displayList() {
        System.out.print("List (first --> last): ");
        Link current = first;
        while (current != null) {
            current.displayLink();
            current = current.next;
        }
        System.out.println("");
    }
}
