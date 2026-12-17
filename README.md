# ReadManhwa - JavaFX MVC

Aplikasi desktop untuk mengelola koleksi manhwa. Project ini merupakan pengembangan dari project ReadManhwa berbasis CLI, dengan mempertahankan nama class utama dan konsep OOP sebelumnya.

## Fitur

- Login demo.
- Dashboard JavaFX dengan daftar manhwa.
- Menambah, mencari, memfilter, melihat detail, menghapus, dan menandai favorit.
- Daftar koleksi menggunakan `ListView<Manhwa>` sesuai contoh komponen ListView pada Modul 14; detail manhwa dibuka melalui klik dua kali.
- Rating untuk manhwa yang mendukung `DapatDinilai`.
- Simulasi unduh chapter untuk manhwa yang mendukung `DapatDiunduh`.
- Penyimpanan kumpulan objek ke `data/data_manhwa.dat` melalui Serialization.
- Pencatatan aktivitas ke `data/log_aktivitas.txt` menggunakan `FileWriter`.
- Pembacaan riwayat menggunakan `File` dan `Scanner`.
- Pemisahan package Model, Controller, dan View (FXML), serta helper dialog.

## Akun demo

- Username: `admin`
- Password: `2112`

## Prasyarat

- JDK 21 atau lebih baru.
- Apache NetBeans dengan dukungan Maven.
- Koneksi internet saat pertama kali Maven mengunduh dependency JavaFX.

Project menggunakan JavaFX 21.0.13.1. JavaFX 21 mendukung JDK 21 dan JDK 17; project ini diset untuk compile dengan Java 21.

## Cara membuka di NetBeans

1. Ekstrak ZIP project ke folder biasa, misalnya `Documents/NetBeansProjects/ReadManhwa-JavaFX`.
2. Buka Apache NetBeans.
3. Pilih **File > Open Project**.
4. Pilih folder `ReadManhwa-JavaFX` yang di dalamnya terdapat file `pom.xml`.
5. Klik **Open Project**.
6. Tunggu NetBeans membaca project Maven dan mengunduh dependency JavaFX.
7. Klik kanan nama project, lalu pilih **Clean and Build**.
8. Klik kanan project, pilih **Run**. Jika menu Run biasa belum menjalankan JavaFX, buka tab **Files** atau jendela Maven Projects, lalu jalankan goal `javafx:run`.

## Menjalankan dari terminal

Dari folder yang memiliki `pom.xml`, jalankan:

```bash
mvn clean javafx:run
```

## Struktur penting project

```text
ReadManhwa-JavaFX/
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   ├── java/com/mycompany/readmanhwa/
│   │   │   ├── Launcher.java
│   │   │   ├── ReadManhwaApp.java
│   │   │   ├── model/
│   │   │   │   ├── Manhwa.java
│   │   │   │   ├── ManhwaOngoing.java
│   │   │   │   ├── ManhwaCompleted.java
│   │   │   │   ├── ManhwaHiatus.java
│   │   │   │   ├── DapatDinilai.java
│   │   │   │   ├── DapatDiunduh.java
│   │   │   │   └── ManhwaRepository.java
│   │   │   ├── controller/
│   │   │   │   ├── LoginController.java
│   │   │   │   └── DashboardController.java
│   │   │   └── util/DialogHelper.java
│   │   └── resources/com/mycompany/readmanhwa/view/
│   │       ├── LoginView.fxml
│   │       ├── DashboardView.fxml
│   │       └── readmanhwa.css
│   └── test/java/com/mycompany/readmanhwa/test/ModelTest.java
└── data/ (dibuat otomatis saat aplikasi pertama kali berjalan)
```

## Pengujian Model tanpa membuka GUI

Buka terminal pada folder project lalu jalankan:

```bash
mvn test-compile
java -ea -cp "target/classes;target/test-classes" com.mycompany.readmanhwa.test.ModelTest
```

Perintah classpath di atas menggunakan pemisah `;` untuk Windows. Pengujian menggunakan Java `assert`, sehingga opsi `-ea` wajib dipakai.

## File data

Aplikasi membuat folder `data` di direktori kerja project. File yang dihasilkan:

- `data/data_manhwa.dat`: kumpulan objek manhwa yang disimpan dengan Serialization.
- `data/log_aktivitas.txt`: riwayat aktivitas dalam bentuk teks.

File data tidak dimasukkan ke Git karena akan dibuat otomatis di komputer masing-masing. Untuk bukti laporan Modul 11, tampilkan kedua file tersebut di File Explorer atau tab Files NetBeans.

## GitHub

Jika project belum terhubung ke repository GitHub:

```bash
git init
git add .
git commit -m "Tugas Praktikum Modul 15"
git branch -M main
git remote add origin https://github.com/USERNAME/NAMA-REPOSITORY.git
git push -u origin main
```

Ganti URL remote dengan URL repository GitHub milik sendiri. Untuk push berikutnya cukup jalankan:

```bash
git add .
git commit -m "Perbarui fitur ReadManhwa"
git push
```

## Contoh skenario UI Black-Box Testing

| ID | Skenario | Langkah / Input | Hasil yang diharapkan |
|---|---|---|---|
| UI-01 | Login valid | Username `admin`, password `2112` | Berpindah dari Scene Login ke Dashboard. |
| UI-02 | Login tidak valid | Masukkan password yang salah | Alert error tampil dan halaman tetap di Login. |
| UI-03 | Tambah manhwa valid | Isi semua kolom dengan data benar | Data muncul di ListView, jumlah koleksi bertambah, file `.dat` diperbarui. |
| UI-04 | Form kosong | Kosongkan judul atau sinopsis | Alert peringatan tampil dan data tidak disimpan. |
| UI-05 | Format angka salah | Isi tahun / rating / chapter dengan huruf | Error format angka tampil, aplikasi tidak crash. |
| UI-06 | Judul duplikat | Tambahkan judul yang sudah ada | Model menolak data duplikat. |
| UI-07 | Persistensi | Tutup dan jalankan ulang aplikasi | Data yang sebelumnya tersimpan dimuat kembali dari `.dat`. |
| UI-08 | Log aktivitas | Buka tab Riwayat Aktivitas | Catatan dari `log_aktivitas.txt` tampil. |
| UI-09 | Hapus data | Pilih manhwa lalu klik Hapus dan setujui konfirmasi | Data terhapus dari daftar dan file penyimpanan. |
| UI-10 | Logout | Klik tombol Logout | Kembali ke Scene Login pada Stage yang sama. |

## Checklist Code Review MVC

- [ ] Package `model` tidak mengimpor class JavaFX.
- [ ] File FXML hanya mengatur tampilan dan mengirim event ke Controller.
- [ ] Model dibuat satu kali di aplikasi utama lalu diberikan ke Controller melalui setter (Dependency Injection).
- [ ] Getter koleksi mengembalikan `Collections.unmodifiableList()`.
- [ ] Operasi file menggunakan try-with-resources dan exception ditangani di lapisan Controller.
