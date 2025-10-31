/**
 * Kelas yang merepresentasikan anggota perpustakaan.
 * Setiap anggota memiliki nama, jumlah buku yang dipinjam, dan batas maksimum peminjaman.
 */
public class Member {
    private String name;
    private int borrowedBooks;
    private static final int MAX_BORROW_LIMIT = 3; // Batas maksimal peminjaman buku

    /**
     * Konstruktor untuk membuat objek Member baru.
     * @param name nama anggota
     */
    public Member(String name) {
        this.name = name;
        this.borrowedBooks = 0;
    }

    /**
     * Mendapatkan nama anggota.
     * @return nama anggota
     */
    public String getName() { return name; }

    /**
     * Mendapatkan jumlah buku yang sedang dipinjam oleh anggota.
     * @return jumlah buku yang dipinjam
     */
    public int getBorrowedBooks() { return borrowedBooks; }

    /**
     * Mengecek apakah anggota masih bisa meminjam buku.
     * @return true jika masih bisa meminjam, false jika sudah mencapai batas
     */
    public boolean canBorrow() {
        return borrowedBooks < MAX_BORROW_LIMIT;
    }

    /**
     * Menambah jumlah buku yang dipinjam sebanyak 1.
     */
    public void borrowOne() { borrowedBooks++; }

    /**
     * Mengurangi jumlah buku yang dipinjam sebanyak 1, jika ada buku yang sedang dipinjam.
     */
    public void returnOne() { if (borrowedBooks > 0) borrowedBooks--; }

    /**
     * Menampilkan informasi anggota ke layar.
     */
    public void displayInfo() {
        System.out.println("Member : " + name);
        System.out.println("Borrowed Books : " + borrowedBooks);
    }
}
