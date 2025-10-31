/**
 * Main class untuk menjalankan simulasi sistem peminjaman buku di perpustakaan.
 * Program ini menambahkan buku, menampilkan daftar buku,
 * melakukan peminjaman dan pengembalian oleh anggota.
 */
public class Main {
    /**
     * Titik awal program.
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Library library = new Library();

        Book b1 = new Book("Refactoring", "Martin Fowler", 2);
        Book b2 = new Book("Clean Code", "Robert Martin", 1);

        library.addBook(b1);
        library.addBook(b2);

        Member m1 = new Member("Grobiel");

        library.showBooks();
        library.borrowBook("Refactoring", m1);
        library.borrowBook("Clean Code", m1);

        System.out.println("\n=== After Borrowing ===");
        m1.displayInfo();

        // Fitur baru: mengembalikan buku
        library.returnBook("Refactoring", m1);

        System.out.println("\n=== After Returning ===");
        m1.displayInfo();
        library.showBooks();
    }
}