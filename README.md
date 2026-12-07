# Manajemen-Buku-Data

## Identitas

- **Nama** : Febi Febrian Fahrani
- **NIM** : L0125011
- **Kelas** : C

Aplikasi Manajemen Data Buku

Deskripsi

Aplikasi Manajemen Data Buku merupakan aplikasi berbasis Java Swing yang digunakan untuk mengelola data buku. Aplikasi ini dibuat untuk mempermudah pengguna dalam menambahkan, melihat, mengubah, menghapus, dan mencari data buku.

Teknologi yang Digunakan

- Java
- Java Swing
- CSV (Comma-Separated Values)
- IntelliJ IDEA

Fitur Aplikasi

1. Tambah Buku: Menambahkan data buku baru.
2. Tampilkan Buku: Menampilkan seluruh data buku dalam tabel.
3. Ubah Buku: Mengubah informasi buku yang sudah tersimpan.
4. Hapus Buku: Menghapus data buku.
5. Cari Buku: Mencari buku berdasarkan kata kunci.
6. Penyimpanan CSV: Menyimpan data buku ke dalam file "buku.csv".

Struktur File

- "BukuApp.java" : Kode utama aplikasi.
- "buku.csv" : File penyimpanan data buku.
- "README.md" : Dokumentasi aplikasi.

Cara Menjalankan Aplikasi

1. Buka project menggunakan IntelliJ IDEA.
2. Pastikan Java Development Kit (JDK) sudah terpasang.
3. Buka file "BukuApp.java".
4. Jalankan program melalui tombol Run.
5. Aplikasi Manajemen Data Buku akan ditampilkan.

Cara Kerja Penyimpanan Data

Data buku yang ditambahkan akan disimpan secara otomatis ke dalam file "buku.csv". Data tersebut dapat dimuat kembali ketika aplikasi dijalankan.

### Materi yang Diterapkan

| Materi | Penerapan |
|---|---|
| File I/O | `FileWriter` dan `BufferedReader` untuk menyimpan dan membaca `buku.csv` |
| Java Exception | `NumberFormatException`, `IllegalArgumentException`, dan `IOException` ditangani dengan `try-catch` |
| String Operation | `trim`, `toUpperCase`, `replace`, `split`, `String.join`, dan `contains` |
| Collections | `ArrayList<Buku>` untuk menyimpan data di memori |

## Cara Menjalankan

```bash
javac BukuApp.java
java BukuApp
```
## Screenshot
## Screenshot

### 1. Tampilan Utama
![Tampilan Utama](tampilan-utama.jpeg)

### 2. Form Tambah Buku
![Form Tambah Buku](form-tambah-buku.jpeg)

### 3. Form Hapus Buku
![Form Hapus Buku](form-hapus-buku.jpeg)



"Form Hapus Buku" (form-hapus-buku.jpeg)
### Tampilan Setelah Tambah Data / Pencarian
![Tampilan Data](screenshots/tampilan-data.png)
