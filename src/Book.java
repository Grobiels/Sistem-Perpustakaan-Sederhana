/**
 * Kelas yang merepresentasikan buku di perpustakaan.
 * Menyimpan informasi judul, penulis, dan stok buku.
 */
public class Book {
    private String title;
    private String author;
    private int stock;

    /**
     * Konstruktor untuk membuat objek Book baru.
     * @param title judul buku
     * @param author nama penulis
     * @param stock jumlah stok buku yang tersedia
     */
    public Book(String title, String author, int stock) {
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    /**
     * Mendapatkan judul buku.
     * @return judul buku
     */
    public String getTitle() { return title; }

    /**
     * Mendapatkan jumlah stok buku yang tersedia.
     * @return jumlah stok buku
     */
    public int getStock() { return stock; }

    /**
     * Menambah stok buku sebanyak jumlah tertentu.
     * @param amount jumlah stok yang akan ditambahkan
     */
    public void addStock(int amount) { stock += amount; }

    /**
     * Mengurangi stok buku sebanyak 1 jika stok masih tersedia.
     * @return true jika berhasil meminjam (stok berkurang), false jika stok habis
     */
    public boolean borrowBook() {
        if (stock > 0) {
            stock--;
            return true;
        }
        return false;
    }

    /**
     * Menampilkan informasi buku ke layar.
     */
    public void displayInfo() {
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Stock : " + stock);
    }
}