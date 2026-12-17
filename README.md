# ReadManhwa

**ReadManhwa** merupakan aplikasi desktop berbasis Java yang digunakan untuk mengelola koleksi bacaan manhwa. Aplikasi ini dibuat untuk membantu pengguna mencatat, mengatur, dan memantau manhwa yang sedang dibaca, sudah selesai dibaca, maupun sedang hiatus.

Project ini dikembangkan sebagai penerapan materi Pemrograman Berorientasi Objek (PBO), mulai dari penggunaan class, inheritance, abstract class, interface, hingga pengembangan antarmuka menggunakan JavaFX dengan pola arsitektur MVC.

## Fitur Aplikasi

### 1. Login
- Halaman login untuk masuk ke aplikasi.
- Validasi username dan password.

### 2. Manajemen Koleksi Manhwa
- Menambahkan data manhwa ke dalam koleksi.
- Melihat daftar manhwa yang tersimpan.
- Menghapus data manhwa.
- Melihat informasi detail manhwa, termasuk sinopsis, genre, penerbit, tahun terbit, status, dan jumlah chapter.

### 3. Kategori Status Bacaan
Manhwa dikelompokkan berdasarkan status bacaan:
- **Ongoing** – Manhwa yang masih berlanjut.
- **Completed** – Manhwa yang sudah tamat.
- **Hiatus** – Manhwa yang sedang berhenti sementara.

### 4. Rating dan Favorit
- Memberikan rating pada manhwa.
- Menandai manhwa sebagai favorit.
- Mengelola daftar bacaan favorit.

### 5. Pencarian dan Filter
- Mencari manhwa berdasarkan judul.
- Mempermudah pengguna menemukan koleksi tertentu.

### 6. Riwayat dan Statistik
- Menampilkan riwayat aktivitas bacaan.
- Menampilkan statistik koleksi manhwa.

### 7. Penyimpanan Data
- Menyimpan data menggunakan mekanisme File I/O dan serialisasi.
- Memungkinkan data koleksi tetap tersedia ketika aplikasi dibuka kembali.

## Teknologi yang Digunakan

- **Java** – Bahasa pemrograman utama.
- **JavaFX** – Membuat antarmuka grafis aplikasi.
- **FXML** – Mengatur struktur tampilan aplikasi.
- **CSS** – Mengatur tampilan dan desain antarmuka.
- **Maven** – Mengelola dependency dan proses build project.
- **JUnit** – Melakukan pengujian pada bagian model aplikasi.
- **Apache NetBeans** – IDE yang digunakan dalam pengembangan.

## Konsep Pemrograman Berorientasi Objek

Project ini menerapkan beberapa konsep PBO, yaitu:

- **Encapsulation** : Mengatur akses terhadap atribut dan method pada class.
- **Inheritance** : Menggunakan class turunan seperti `ManhwaOngoing`, `ManhwaCompleted`, dan `ManhwaHiatus`.
- **Abstraction** : Menggunakan abstract class `Manhwa`.
- **Polymorphism** : Menggunakan perilaku berbeda pada objek berdasarkan jenis manhwa.
- **Interface** : Menggunakan `DapatDinilai` dan `DapatDiunduh` sebagai kontrak perilaku.
- **MVC (Model-View-Controller)** : Memisahkan pengelolaan data, tampilan, dan alur aplikasi.

## Struktur Project

```text
ReadManhwa/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/mycompany/readmanhwa/
    │   │       ├── Launcher.java
    │   │       ├── ReadManhwaApp.java
    │   │       ├── controller/
    │   │       ├── model/
    │   │       └── util/
    │   └── resources/
    │       └── com/mycompany/readmanhwa/view/
    │           ├── LoginView.fxml
    │           ├── DashboardView.fxml
    │           └── readmanhwa.css
    └── test/
        └── java/
            └── com/mycompany/readmanhwa/test/
                └── ModelTest.java
```


## Informasi Login

Untuk mencoba aplikasi, gunakan akun demo berikut:

| Keterangan | Informasi |
|---|---|
| Username | `admin` |
| Password | `2112` |

## Pengembang

Project ini dikembangkan sebagai bagian dari tugas mata kuliah **Pemrograman Berorientasi Objek (PBO)**.

**Repository:** [github.com/aydipratiwi/ReadManhwa](https://github.com/aydipratiwi/ReadManhwa)

---

*ReadManhwa – Manage Your Manhwa Collection.*
