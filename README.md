# Sistem Rekomendasi Pengambilan Mata Kuliah

Proyek 2 Algoritma dan Struktur Data. Program membaca daftar mata kuliah, prasyarat, dan MK yang sudah lulus,
lalu menampilkan MK yang bisa diambil semester berikutnya serta MK yang belum bisa diambil beserta alasannya.

Struktur data dibuat sendiri tanpa koleksi bawaan Java: graf berarah (adjacency list) dan singly linked list.
Penjelasan lengkap ada di [Laporan.pdf](Laporan.pdf).

## Isi repository

| Berkas | Keterangan |
|---|---|
| `src/Main.java` | Membaca input, menentukan rekomendasi, mencetak output |
| `src/Graph.java` | Graf mata kuliah (adjacency list) dan DFS prasyarat |
| `src/LinkedList.java` | Singly linked list buatan sendiri |
| `src/MataKuliah.java` | Simpul graf (data satu mata kuliah) |
| `matakuliah.csv` | Kode, nama, SKS, semester, dan periode tiap MK |
| `prasyarat.csv` | Pasangan MK prasyarat dan MK yang membutuhkannya |
| `mhs_01.txt` – `mhs_03.txt` | Contoh data mahasiswa |
| `Laporan.pdf` | Laporan proyek |
| `kelompok.md` | Nama dan NIM anggota kelompok |

## Cara menjalankan

```
javac -d out src/*.java
java -cp out Main matakuliah.csv prasyarat.csv mhs_01.txt
```

Ganti `mhs_01.txt` dengan `mhs_02.txt` atau `mhs_03.txt` untuk mencoba data mahasiswa lain.
