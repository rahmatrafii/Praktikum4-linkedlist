package LinkedList;

class Link {
    public int Data;
    public Link next;

    public Link(int Data) {
        this.Data = Data;
    }

    public void displayLink() {
        // Kesalahan 1: Menggunakan tanda kutip yang salah (”)
        System.out.print(Data + " ");
    }
}