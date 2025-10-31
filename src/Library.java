import java.util.ArrayList;

/**
 * Kelas yang merepresentasikan perpustakaan.
 * Menyimpan daftar buku, serta menyediakan fitur untuk menambah, meminjam, dan mengembalikan buku.
 */
public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    /**
     * Menambahkan buku ke daftar perpustakaan.
     * @param b objek Book yang akan ditambahkan
     */
    public void addBook(Book b) {
        books.add(b);
    }

    /**
     * Menampilkan seluruh daftar buku yang tersedia di perpustakaan.
     */
    public void showBooks() {
        System.out.println("=== Book List ===");
        for (Book b : books) {
            b.displayInfo();
            System.out.println();
        }
    }

    /**
     * Meminjam buku berdasarkan judul oleh anggota tertentu.
     * Jika stok habis atau anggota sudah mencapai batas peminjaman, peminjaman gagal.
     * @param title judul buku yang ingin dipinjam
     * @param member anggota yang meminjam buku
     */
    public void borrowBook(String title, Member member) {
        Book book = findBook(title);
        if (book != null && member.canBorrow() && book.borrowBook()) {
            member.borrowOne();
            Transaction t = new Transaction(member, book);
            t.printTransaction();
        } else {
            System.out.println("Borrow failed!");
        }
    }

    /**
     * Mengembalikan buku berdasarkan judul oleh anggota tertentu.
     * Menambah stok buku dan mengurangi jumlah buku yang sedang dipinjam oleh anggota.
     * @param title judul buku yang dikembalikan
     * @param member anggota yang mengembalikan buku
     */
    public void returnBook(String title, Member member) {
        Book book = findBook(title);
        if (book != null) {
            book.addStock(1);
            member.returnOne();
            System.out.println(member.getName() + " has returned \"" + book.getTitle() + "\"");
        } else {
            System.out.println("Book not found!");
        }
    }

    /**
     * Mencari buku berdasarkan judul.
     * @param title judul buku yang dicari
     * @return objek Book jika ditemukan, null jika tidak ada
     */
    private Book findBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }
}