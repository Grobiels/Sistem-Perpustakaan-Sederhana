# 📚 Sistem Perpustakaan Sederhana (Java)

Program ini merupakan simulasi sederhana dari sistem manajemen perpustakaan menggunakan bahasa Java.  
Fitur yang tersedia mencakup peminjaman dan pengembalian buku oleh member.

## 🚀 Fitur Utama
- Menambahkan buku ke dalam perpustakaan
- Menampilkan daftar buku
- Peminjaman buku oleh member
- Pengembalian buku (fitur baru)
- Pembatasan jumlah buku maksimal yang bisa dipinjam oleh member

## 🧱 Struktur Kelas
| Kelas | Deskripsi |
|-------|------------|
| `Book` | Menyimpan informasi buku (judul, penulis, stok) |
| `Member` | Menyimpan data anggota perpustakaan dan jumlah pinjaman |
| `Library` | Mengelola koleksi buku, proses peminjaman, dan pengembalian |
| `Transaction` | Mencatat transaksi peminjaman buku |
| `Main` | Titik awal eksekusi program |

## 🧩 Cara Menjalankan
1. Pastikan Java telah terinstal di perangkat.
2. Simpan semua file `.java` di dalam satu folder.
3. Jalankan perintah berikut di terminal:
   ```bash
   javac *.java
   java Main
